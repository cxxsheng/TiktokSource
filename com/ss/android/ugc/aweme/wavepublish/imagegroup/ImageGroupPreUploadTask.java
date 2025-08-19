package com.ss.android.ugc.aweme.wavepublish.imagegroup;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0T42;
import X.C0T50;
import X.C753920Tb1;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageGroupPreUploadTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int g = 0;
    public BDImageUploader a;
    public final Map<String, BDImageInfo> b = new LinkedHashMap();
    public final Map<String, Integer> c = new LinkedHashMap();
    public long d;
    public long e;
    public long f;

    public static final List<ImageEditBean> LIZLLL(C0T42 c0t42) {
        Object next;
        BaseShortVideoContext editModel;
        VideoPublishEditModel videoPublishEditModel;
        ImageAlbumData imageAlbumData;
        PublishModel publishModel;
        Iterator<T> it = c0t42.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0T50) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T50)) {
            next = null;
        }
        C0T50 c0t50 = (C0T50) next;
        if (c0t50 != null && (publishModel = c0t50.LIZ) != null) {
            editModel = publishModel.getEditModel();
        } else {
            editModel = null;
        }
        if (!(editModel instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) editModel) == null || (imageAlbumData = videoPublishEditModel.getImageAlbumData()) == null) {
            return null;
        }
        return imageAlbumData.getImageAlbumItems();
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BDImageUploader bDImageUploader = this.a;
        if (bDImageUploader != null) {
            bDImageUploader.cancelUpload();
        }
        C753920Tb1.LIZIZ("start cancel pre upload");
        super.LIZ(cause, callback);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0104, code lost:
    
        if (r6 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0106, code lost:
    
        ((X.C0T5N) r6).LIZIZ(new kotlin.jvm.internal.ALambdaS849S0100000_18((com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask) r8, 902));
        r2 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0114, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0116, code lost:
    
        r2.setAbstractListener(new X.C753870Taw(r8, r16, r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x011e, code lost:
    
        r0 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0120, code lost:
    
        if (r0 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0122, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0128, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012a, code lost:
    
        r0.setListener(new com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask$run$4(r8, r9, r16, (com.bytedance.wave.core.WaveNode.StartNodeCallback) r17, r12, r13, r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0134, code lost:
    
        if (com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport.LIZ() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0136, code lost:
    
        r0 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0138, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013a, code lost:
    
        r0.setProcessActionType(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013d, code lost:
    
        r0 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013f, code lost:
    
        if (r0 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0141, code lost:
    
        r0.setEnableCommitUpload(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0144, code lost:
    
        r6 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0146, code lost:
    
        if (r6 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0148, code lost:
    
        r6.setFilePath(r13.size(), (java.lang.String[]) r13.toArray(new java.lang.String[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0158, code lost:
    
        r0 = r8.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015a, code lost:
    
        if (r0 == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015c, code lost:
    
        r0.start();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.Iterator] */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.C0T42 r16, X.C0R93 r17) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask.LIZJ(X.0T42, X.0R93):void");
    }
}
