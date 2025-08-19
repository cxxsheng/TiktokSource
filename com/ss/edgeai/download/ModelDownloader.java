package com.ss.edgeai.download;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.edgeai.executor.Executors;
import com.ss.edgeai.remote.Response;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes47.dex */
public class ModelDownloader {
    public static WeakReference<ModelDownloader> sSharedDownloader;
    public final List<String> downloading = new LinkedList();
    public final File fileDir;

    public interface Callback {
        void onError(IOException iOException);

        void onSuccess(String str);
    }

    public ModelDownloader(File file) {
        this.fileDir = file;
    }

    public static ModelDownloader getSharedDownloader(File file) {
        ModelDownloader modelDownloader;
        WeakReference<ModelDownloader> weakReference = sSharedDownloader;
        if (weakReference == null || (modelDownloader = weakReference.get()) == null || !modelDownloader.fileDir.equals(file)) {
            ModelDownloader modelDownloader2 = new ModelDownloader(file);
            sSharedDownloader = new WeakReference<>(modelDownloader2);
            return modelDownloader2;
        }
        return modelDownloader;
    }

    public void download(final Response.Model model, final Callback callback) {
        if (this.downloading.contains(model.name)) {
            return;
        }
        this.downloading.add(model.name);
        Executors.io().execute(new Runnable() { // from class: X.1G8c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$download$2(model, callback);
            }
        });
    }

    private void download(Response.Model model, File file) throws IOException {
        List<String> list;
        if (model != null) {
            if (file != null) {
                Response.ModelFileUrl modelFileUrl = model.fileUrl;
                if (modelFileUrl != null && modelFileUrl.uri != null && (list = modelFileUrl.urlList) != null && !list.isEmpty()) {
                    Iterator<String> it = model.fileUrl.urlList.iterator();
                    IOException e = null;
                    while (it.hasNext()) {
                        try {
                            new FileDownloader(it.next(), file, model.fileUrl.uri).download();
                            return;
                        } catch (IOException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.edg.do.mod12", "dow", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                    throw e;
                }
                throw new IOException("model object is not valid");
            }
            throw new IOException("model path object is null");
        }
        throw new IOException("model object is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$download$2(final Response.Model model, final Callback callback) {
        try {
            File file = this.fileDir;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(model.name);
            sb.append("_");
            sb.append(model.version);
            final File file2 = new File(file, StringBuilderCache.release(sb));
            download(model, file2);
            Executors.ai().execute(new Runnable() { // from class: X.1G8a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$0(model, callback, file2);
                }
            });
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.do.mod12", "lam102", "java/io/IOException", ProfileManager.VERSION);
            Executors.ai().execute(new Runnable() { // from class: X.1G8b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$1(model, callback, e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$0(Response.Model model, Callback callback, File file) {
        this.downloading.remove(model.name);
        callback.onSuccess(file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$1(Response.Model model, Callback callback, IOException iOException) {
        this.downloading.remove(model.name);
        callback.onError(iOException);
    }
}
