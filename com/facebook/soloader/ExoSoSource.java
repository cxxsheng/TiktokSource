package com.facebook.soloader;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.soloader.UnpackingSoSource;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes41.dex */
public final class ExoSoSource extends UnpackingSoSource {

    public final class ExoUnpacker extends UnpackingSoSource.Unpacker {
        public final FileDso[] mDsos;

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public UnpackingSoSource.DsoManifest getDsoManifest() {
            return new UnpackingSoSource.DsoManifest(this.mDsos);
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        public UnpackingSoSource.InputDsoIterator openDsoIterator() {
            return new FileBackedInputDsoIterator();
        }

        public final class FileBackedInputDsoIterator extends UnpackingSoSource.InputDsoIterator {
            public int mCurrentDso;

            @Override // com.facebook.soloader.UnpackingSoSource.InputDsoIterator
            public boolean hasNext() {
                if (this.mCurrentDso < ExoUnpacker.this.mDsos.length) {
                    return true;
                }
                return false;
            }

            @Override // com.facebook.soloader.UnpackingSoSource.InputDsoIterator
            public UnpackingSoSource.InputDso next() throws IOException {
                FileDso[] fileDsoArr = ExoUnpacker.this.mDsos;
                int i = this.mCurrentDso;
                this.mCurrentDso = i + 1;
                FileDso fileDso = fileDsoArr[i];
                FileInputStream fileInputStream = new FileInputStream(fileDso.backingFile);
                try {
                    return new UnpackingSoSource.InputDsoStream(fileDso, fileInputStream);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }

            public FileBackedInputDsoIterator() {
            }
        }

        public ExoUnpacker(UnpackingSoSource unpackingSoSource) throws IOException {
            Context context = ExoSoSource.this.mContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/data/local/tmp/exopackage/");
            sb.append(context.getPackageName());
            sb.append("/native-libs/");
            File file = new File(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            for (String str : SysUtil.getSupportedAbis()) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    linkedHashSet.add(str);
                    File file3 = new File(file2, "metadata.txt");
                    if (file3.isFile()) {
                        FileReader fileReader = new FileReader(file3);
                        try {
                            BufferedReader bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        if (line.length() != 0) {
                                            int iIndexOf = line.indexOf(32);
                                            if (iIndexOf != -1) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(line.substring(i, iIndexOf));
                                                sb2.append(".so");
                                                String strRelease = StringBuilderCache.release(sb2);
                                                int size = arrayList.size();
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < size) {
                                                        if (((FileDso) arrayList.get(i2)).name.equals(strRelease)) {
                                                            break;
                                                        } else {
                                                            i2++;
                                                        }
                                                    } else {
                                                        String strSubstring = line.substring(iIndexOf + 1);
                                                        arrayList.add(new FileDso(strRelease, strSubstring, new File(file2, strSubstring)));
                                                        break;
                                                    }
                                                }
                                                i = 0;
                                            } else {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("illegal line in exopackage metadata: [");
                                                sb3.append(line);
                                                sb3.append("]");
                                                throw new RuntimeException(StringBuilderCache.release(sb3));
                                            }
                                        }
                                    } else {
                                        bufferedReader.close();
                                        fileReader.close();
                                        break;
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                fileReader.close();
                                throw th;
                            } finally {
                                th.addSuppressed(th);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            unpackingSoSource.setSoSourceAbis((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            this.mDsos = (FileDso[]) arrayList.toArray(new FileDso[arrayList.size()]);
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    public UnpackingSoSource.Unpacker makeUnpacker(byte b) {
        return new ExoUnpacker(this);
    }

    public ExoSoSource(Context context, String str) {
        super(context, str);
    }

    public static final class FileDso extends UnpackingSoSource.Dso {
        public final File backingFile;

        public FileDso(String str, String str2, File file) {
            super(str, str2);
            this.backingFile = file;
        }
    }
}
