package org.eclipse.mat.parser.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IThreadStack;

/* loaded from: classes49.dex */
public class ThreadStackHelper {
    public static int readLineNumber(String str) {
        return Integer.valueOf(str.substring(str.indexOf("line=") + 5)).intValue();
    }

    public static long readThreadAddres(String str) {
        int iIndexOf = str.indexOf("0x");
        if (iIndexOf < 0) {
            return -1L;
        }
        return new BigInteger(str.substring(iIndexOf + 2), 16).longValue();
    }

    public static HashMapIntObject<IThreadStack> loadThreadsData(ISnapshot iSnapshot) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iSnapshot.getSnapshotInfo().getPrefix());
        sb.append("threads");
        File file = new File(StringBuilderCache.release(sb));
        BufferedReader bufferedReader2 = null;
        if (!file.exists()) {
            return null;
        }
        HashMapIntObject<IThreadStack> hashMapIntObject = new HashMapIntObject<>();
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (bufferedReader2 == null) {
                throw th;
            }
        }
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                String strTrim = line.trim();
                if (strTrim.startsWith("Thread")) {
                    long threadAddres = readThreadAddres(strTrim);
                    ArrayList arrayList = new ArrayList();
                    HashMapIntObject hashMapIntObject2 = new HashMapIntObject();
                    for (String line2 = bufferedReader.readLine(); line2 != null && !line2.equals(""); line2 = bufferedReader.readLine()) {
                        arrayList.add(line2.trim());
                    }
                    String line3 = bufferedReader.readLine();
                    if (line3 != null && line3.trim().startsWith("locals")) {
                        line3 = bufferedReader.readLine();
                        while (line3 != null && !line3.equals("")) {
                            int lineNumber = readLineNumber(line3);
                            if (lineNumber >= 0) {
                                int localId = readLocalId(line3, iSnapshot);
                                ArrayInt arrayInt = (ArrayInt) hashMapIntObject2.get(lineNumber);
                                if (arrayInt == null) {
                                    arrayInt = new ArrayInt();
                                    hashMapIntObject2.put(lineNumber, arrayInt);
                                }
                                arrayInt.add(localId);
                            }
                            line3 = bufferedReader.readLine();
                        }
                    }
                    if (threadAddres != -1) {
                        int iMapAddressToId = iSnapshot.mapAddressToId(threadAddres);
                        hashMapIntObject.put(iMapAddressToId, new ThreadStackImpl(iMapAddressToId, buildFrames(arrayList, hashMapIntObject2)));
                    }
                    if (line3 != null) {
                    }
                }
            }
            try {
                bufferedReader.close();
            } catch (Exception unused) {
            }
            return hashMapIntObject;
        } catch (IOException e2) {
            e = e2;
            bufferedReader2 = bufferedReader;
            throw new SnapshotException(e);
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            try {
                bufferedReader2.close();
                throw th;
            } catch (Exception unused2) {
                throw th;
            }
        }
    }

    public static StackFrameImpl[] buildFrames(List<String> list, HashMapIntObject<ArrayInt> hashMapIntObject) {
        int[] array;
        int size = list.size();
        StackFrameImpl[] stackFrameImplArr = new StackFrameImpl[size];
        for (int i = 0; i < size; i++) {
            ArrayInt arrayInt = hashMapIntObject.get(i);
            if (arrayInt != null && arrayInt.size() > 0) {
                array = arrayInt.toArray();
            } else {
                array = null;
            }
            stackFrameImplArr[i] = new StackFrameImpl(list.get(i), array);
        }
        return stackFrameImplArr;
    }

    public static int readLocalId(String str, ISnapshot iSnapshot) {
        int iIndexOf = str.indexOf("0x");
        return iSnapshot.mapAddressToId(new BigInteger(str.substring(iIndexOf + 2, str.indexOf(44, iIndexOf)), 16).longValue());
    }
}
