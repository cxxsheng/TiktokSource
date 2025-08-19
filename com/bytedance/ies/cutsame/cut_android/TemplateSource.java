package com.bytedance.ies.cutsame.cut_android;

import X.AbstractBinderC1112430ewg;
import X.BinderC1113630eyc;
import X.C1097210eY8;
import X.C1113730eym;
import X.C1113790eys;
import X.C1113830eyw;
import X.C1787100wUr;
import X.InterfaceC1113720eyl;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.cut_android.PrepareListener;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher;
import com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcherCallBack;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.ies.cutsameconsumer.templatemodel.Crop;
import com.bytedance.ies.cutsameconsumer.templatemodel.TailSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes19.dex */
public class TemplateSource extends AbstractBinderC1112430ewg {
    public final Context a;
    public ICutReporter b;
    public long c;
    public final CutSource d;
    public final String e;
    public int f;
    public final Set<PrepareListener> g;
    public final Set<InterfaceC1113720eyl> h;
    public final HashMap<ResourceFetcher.ResourceSchema, ResourceFetcher> i;

    public static float LLJJI(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static native long nativeClone(long j);

    public static native long nativeCreate(String str, String str2, String str3, String str4);

    public static native String nativeGetTailSegment(long j);

    public static native TemplateModel nativeGetTemplateModel(long j);

    public static native String nativeGetTextSegments(long j);

    public static native String nativeGetVideoSegments(long j);

    public static native void nativePrepare(long j, int i);

    public static native void nativeRelease(long j);

    public static native void nativeSetPrepareListener(long j, PrepareListener prepareListener);

    public static native void nativeSetReporter(long j, ICutReporter iCutReporter);

    public static native void nativeSetResourceFetcher(long j, ResourceFetcher resourceFetcher);

    public static native int nativeSetTailSegment(long j, TailSegment tailSegment);

    public static native int nativeSetTextSegments(long j, TextSegment[] textSegmentArr);

    public static native int nativeSetVideoSegments(long j, VideoSegment[] videoSegmentArr);

    public final TemplateModel LLJJIII() {
        if (LLJJIJIL()) {
            return null;
        }
        return nativeGetTemplateModel(this.c);
    }

    public final boolean LLJJIJIL() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    static {
        TemplateSDK templateSDK = TemplateSDK.LIZ;
        if (TemplateSDK.LIZJ == null) {
            TemplateSDK.LIZJ = new C1113730eym();
        }
        C1113730eym c1113730eym = TemplateSDK.LIZJ;
        if (c1113730eym != null) {
            c1113730eym.LIZ("CutSameJni");
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.c != 0) {
                C1113830eyw.LJ("cut.TemplateSource", "You forget to release TemplateSource !!");
                LLJJJIL();
            }
        } finally {
            super.finalize();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateSource[");
        sb.append(this.c);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final List<TextSegment> LLJJIJI() {
        if (LLJJIJIL()) {
            return new ArrayList();
        }
        String strNativeGetTextSegments = nativeGetTextSegments(this.c);
        ArrayList arrayList = new ArrayList();
        TextSegment[] textSegmentArrListFromJson = TextSegment.listFromJson(strNativeGetTextSegments);
        if (textSegmentArrListFromJson != null) {
            Collections.addAll(arrayList, textSegmentArrListFromJson);
        }
        return arrayList;
    }

    public final List<VideoSegment> LLJJIJIIJIL() {
        if (LLJJIJIL()) {
            return new ArrayList();
        }
        String strNativeGetVideoSegments = nativeGetVideoSegments(this.c);
        ArrayList arrayList = new ArrayList();
        VideoSegment[] videoSegmentArrListFromJson = VideoSegment.listFromJson(strNativeGetVideoSegments);
        if (videoSegmentArrListFromJson != null) {
            Collections.addAll(arrayList, videoSegmentArrListFromJson);
        }
        return arrayList;
    }

    public final void LLJJJ() {
        C1113830eyw.LIZLLL("cut.TemplateSource", "prepareAsync");
        if (LLJJIJIL()) {
            return;
        }
        final long jNativeClone = nativeClone(this.c);
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0Tp0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    TemplateSource.nativePrepare(jNativeClone, 0);
                    this.b.LLJJJJ(jUptimeMillis);
                } finally {
                    TemplateSource.nativeRelease(jNativeClone);
                }
            }
        }));
    }

    public final void LLJJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseObject : ");
        sb.append(this.c);
        C1113830eyw.LIZLLL("cut.TemplateSource", StringBuilderCache.release(sb));
        ((HashSet) this.h).clear();
        ((HashSet) this.g).clear();
        this.i.clear();
        long j = this.c;
        if (j != 0) {
            nativeRelease(j);
            this.c = 0L;
        }
    }

    public final void LLJJJJLIIL(ICutReporter iCutReporter) {
        this.b = iCutReporter;
        nativeSetReporter(this.c, iCutReporter);
    }

    public final void LLJJ(PrepareListener prepareListener) {
        C1113830eyw.LIZ("cut.TemplateSource", "setPrepareListener");
        if (LLJJIJIL()) {
            return;
        }
        ((HashSet) this.g).add(prepareListener);
    }

    public final void LLJJJJJIL(C1787100wUr c1787100wUr) {
        C1113830eyw.LIZ("cut.TemplateSource", "setNetworkFileFetcher");
        if (LLJJIJIL()) {
            return;
        }
        this.i.put(ResourceFetcher.ResourceSchema.NORMAL, c1787100wUr);
    }

    public final void LLJJL(List list) {
        if (LLJJIJIL()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        TextSegment[] textSegmentArr = new TextSegment[arrayList.size()];
        arrayList.toArray(textSegmentArr);
        nativeSetTextSegments(this.c, textSegmentArr);
    }

    public final void LLJJJJ(long j) {
        ICutReporter iCutReporter = this.b;
        if (iCutReporter != null) {
            iCutReporter.report(1, String.valueOf(this.f), String.valueOf(SystemClock.uptimeMillis() - j), this.d.b.getDesc(), this.d.a, "", "");
        }
    }

    public final void LLJJLIIIJLLLLLLLZ(List list) {
        if (LLJJIJIL()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            if (!URLUtil.isValidUrl(videoSegment.LIZJ())) {
                videoSegment.LIZ();
                if (VideoSegment.getIsMutableNative(videoSegment.LIZ)) {
                    FileUtils fileUtils = FileUtils.LIZ;
                    Context context = this.a;
                    String strLIZJ = videoSegment.LIZJ();
                    fileUtils.getClass();
                    if (!FileUtils.LJFF(context, strLIZJ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setVideoSegments found invalid file id = ");
                        videoSegment.LIZ();
                        sb.append(VideoSegment.getMaterialIdNative(videoSegment.LIZ));
                        sb.append(", path = ");
                        sb.append(videoSegment.LIZJ());
                        C1113830eyw.LJ("cut.TemplateSource", StringBuilderCache.release(sb));
                        videoSegment.LIZ();
                        VideoSegment.setPathNative(videoSegment.LIZ, "");
                    }
                }
            }
        }
        Context context2 = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            VideoSegment videoSegment2 = (VideoSegment) arrayList.get(i);
            Crop cropLIZIZ = videoSegment2.LIZIZ();
            cropLIZIZ.LIZ();
            float upperLeftXNative = (float) Crop.getUpperLeftXNative(cropLIZIZ.LIZ);
            cropLIZIZ.LIZ();
            float upperLeftYNative = (float) Crop.getUpperLeftYNative(cropLIZIZ.LIZ);
            cropLIZIZ.LIZ();
            float lowerRightXNative = (float) Crop.getLowerRightXNative(cropLIZIZ.LIZ);
            cropLIZIZ.LIZ();
            float lowerRightYNative = (float) Crop.getLowerRightYNative(cropLIZIZ.LIZ);
            ItemCrop itemCrop = new ItemCrop(upperLeftXNative, upperLeftYNative, lowerRightXNative, lowerRightYNative);
            videoSegment2.LIZ();
            String alignModeNative = VideoSegment.getAlignModeNative(videoSegment2.LIZ);
            String strLIZJ2 = videoSegment2.LIZJ();
            videoSegment2.LIZ();
            int widthNative = (int) VideoSegment.getWidthNative(videoSegment2.LIZ);
            videoSegment2.LIZ();
            int heightNative = (int) VideoSegment.getHeightNative(videoSegment2.LIZ);
            if ("align_video".equals(alignModeNative) && upperLeftXNative == 0.0f && upperLeftYNative == 0.0f) {
                float fMax = 1.0f;
                if (lowerRightXNative == 1.0f && lowerRightYNative == 1.0f) {
                    C1097210eY8 c1097210eY8LIZ = MediaUtil.LIZ.LIZ(context2, strLIZJ2);
                    int i2 = c1097210eY8LIZ.LIZIZ;
                    int i3 = c1097210eY8LIZ.LIZJ;
                    int i4 = c1097210eY8LIZ.LIZLLL;
                    if (i4 == 90 || i4 == 270) {
                        i3 = i2;
                        i2 = i3;
                    }
                    if (i2 > 0 && i3 > 0) {
                        fMax = Math.max(widthNative / i2, heightNative / i3);
                    }
                    float f = i2 * fMax;
                    float f2 = widthNative;
                    float f3 = i3 * fMax;
                    float f4 = heightNative;
                    itemCrop = new ItemCrop(LLJJI((((int) (f - f2)) * 0.5f) / f), LLJJI((((int) (f3 - f4)) * 0.5f) / f3), LLJJI((((int) (f2 + f)) * 0.5f) / f), LLJJI((((int) (f4 + f3)) * 0.5f) / f3));
                }
            }
            Crop crop = new Crop();
            double d = itemCrop.a;
            crop.LIZ();
            Crop.setUpperLeftXNative(crop.LIZ, d);
            double d2 = itemCrop.b;
            crop.LIZ();
            Crop.setUpperLeftYNative(crop.LIZ, d2);
            double d3 = itemCrop.c;
            crop.LIZ();
            Crop.setUpperRightXNative(crop.LIZ, d3);
            double d4 = itemCrop.b;
            crop.LIZ();
            Crop.setUpperRightYNative(crop.LIZ, d4);
            double d5 = itemCrop.a;
            crop.LIZ();
            Crop.setLowerLeftXNative(crop.LIZ, d5);
            double d6 = itemCrop.d;
            crop.LIZ();
            Crop.setLowerLeftYNative(crop.LIZ, d6);
            double d7 = itemCrop.c;
            crop.LIZ();
            Crop.setLowerRightXNative(crop.LIZ, d7);
            double d8 = itemCrop.d;
            crop.LIZ();
            Crop.setLowerRightYNative(crop.LIZ, d8);
            videoSegment2.LIZ();
            VideoSegment.setCropNative(videoSegment2.LIZ, crop);
        }
        VideoSegment[] videoSegmentArr = new VideoSegment[arrayList.size()];
        arrayList.toArray(videoSegmentArr);
        nativeSetVideoSegments(this.c, videoSegmentArr);
    }

    public TemplateSource(Context context, CutSource cutSource, String str, String str2) {
        this(context, cutSource, str, str2, null);
    }

    public TemplateSource(Context context, CutSource cutSource, String str, String str2, String str3) {
        String strRelease;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "TemplateSource_<init>_mainHandler");
        this.b = new BinderC1113630eyc("cutsame.report");
        this.f = 0;
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashMap<>();
        final WeakReference weakReference = new WeakReference(this);
        ResourceFetcher resourceFetcher = new ResourceFetcher(weakReference) { // from class: X.0eyi
            public final WeakReference<TemplateSource> a;

            {
                this.a = weakReference;
            }

            @Override // com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher
            public final void fetch(String str4, ResourceFetcherCallBack resourceFetcherCallBack) {
                TemplateSource templateSource = this.a.get();
                if (templateSource == null) {
                    return;
                }
                C1113710eyk c1113710eykLIZ = C1113710eyk.LIZ(str4);
                if (c1113710eykLIZ == null) {
                    resourceFetcherCallBack.notifyError(-1, "unknown input");
                    return;
                }
                ResourceFetcher c2239871Ces = templateSource.i.get(c1113710eykLIZ.LIZ);
                if (c2239871Ces == null) {
                    if (ResourceFetcher.ResourceSchema.EFFECT == c1113710eykLIZ.LIZ) {
                        EffectManager effectManagerLIZLLL = EffectManagerSingleton.LIZ.LIZLLL(templateSource.a, templateSource.e);
                        HashMap<ResourceFetcher.ResourceSchema, ResourceFetcher> map = templateSource.i;
                        ResourceFetcher.ResourceSchema resourceSchema = c1113710eykLIZ.LIZ;
                        c2239871Ces = new C2239871Ces(effectManagerLIZLLL);
                        map.put(resourceSchema, c2239871Ces);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can not find fetcher for schema : ");
                        sb.append(c1113710eykLIZ.LIZ.name());
                        resourceFetcherCallBack.notifyError(-1, StringBuilderCache.release(sb));
                        return;
                    }
                }
                c2239871Ces.fetch(c1113710eykLIZ.LIZIZ, resourceFetcherCallBack);
            }
        };
        final WeakReference weakReference2 = new WeakReference(this);
        PrepareListener prepareListener = new PrepareListener(weakReference2) { // from class: X.0eyh
            public final WeakReference<TemplateSource> LIZ;

            {
                this.LIZ = weakReference2;
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onPreSuccess(TemplateModel templateModel) {
                TemplateSource templateSource = this.LIZ.get();
                if (templateSource == null) {
                    return;
                }
                Iterator it = ((HashSet) templateSource.g).iterator();
                while (it.hasNext()) {
                    ((PrepareListener) it.next()).onPreSuccess(templateModel);
                }
                ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(templateSource.LLJJIJIIJIL());
                ArrayList<TextItem> arrayListLIZJ = C1113650eye.LIZJ(templateSource.LLJJIJI());
                Iterator it2 = ((HashSet) templateSource.h).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1113720eyl) it2.next()).LLILLL(arrayListLIZLLL, arrayListLIZJ);
                }
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onSuccess(TemplateModel templateModel) {
                TemplateSource templateSource = this.LIZ.get();
                if (templateSource == null) {
                    return;
                }
                templateSource.f = 0;
                Iterator it = ((HashSet) templateSource.g).iterator();
                while (it.hasNext()) {
                    ((PrepareListener) it.next()).onSuccess(templateModel);
                }
                ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(templateSource.LLJJIJIIJIL());
                ArrayList<TextItem> arrayListLIZJ = C1113650eye.LIZJ(templateSource.LLJJIJI());
                Iterator it2 = ((HashSet) templateSource.h).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1113720eyl) it2.next()).LJJJJLI(arrayListLIZLLL, arrayListLIZJ);
                }
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(int i, String str4) {
                TemplateSource templateSource = this.LIZ.get();
                if (templateSource == null) {
                    return;
                }
                templateSource.f = i;
                Iterator it = ((HashSet) templateSource.g).iterator();
                while (it.hasNext()) {
                    ((PrepareListener) it.next()).onError(i, str4);
                }
                Iterator it2 = ((HashSet) templateSource.h).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1113720eyl) it2.next()).onError(i, str4);
                }
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onProgress(float f, String str4) {
                TemplateSource templateSource = this.LIZ.get();
                if (templateSource == null) {
                    return;
                }
                Iterator it = ((HashSet) templateSource.g).iterator();
                while (it.hasNext()) {
                    ((PrepareListener) it.next()).onProgress(f, str4);
                }
                Iterator it2 = ((HashSet) templateSource.h).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1113720eyl) it2.next()).onProgress(f);
                }
            }
        };
        this.a = context.getApplicationContext();
        this.d = cutSource;
        this.e = TextUtils.isEmpty(str) ? "cn" : str;
        TemplateSDK templateSDK = TemplateSDK.LIZ;
        TemplateSDK.LIZIZ = context.getApplicationContext();
        String strRelease2 = cutSource.a;
        int i = C1113790eys.LIZ[cutSource.b.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        throw new RuntimeException("unknown CutSourceType");
                    }
                } else if (TextUtils.isEmpty(cutSource.a)) {
                    throw new NullPointerException("source is empty");
                }
                strRelease = "";
            } else if (!TextUtils.isEmpty(cutSource.a)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.TEMPLATE_WORKSPACE));
                sb.append("/");
                sb.append(cutSource.a);
                strRelease2 = StringBuilderCache.release(sb);
                strRelease = strRelease2;
            } else {
                throw new NullPointerException("source is empty");
            }
        } else if (!TextUtils.isEmpty(cutSource.a)) {
            str3 = TextUtils.isEmpty(str3) ? TemplateFilesManager.LIZ(cutSource.a) : str3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.TEMPLATE_CACHE));
            sb2.append("/");
            sb2.append(str3);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            throw new NullPointerException("source is empty");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("constructor : source=");
        sb3.append(cutSource);
        sb3.append(", initFolder=");
        sb3.append(strRelease);
        sb3.append(",zipMd5 = ");
        sb3.append(str2);
        C1113830eyw.LIZ("cut.TemplateSource", StringBuilderCache.release(sb3));
        long jNativeCreate = nativeCreate(strRelease, cutSource.b.getDesc(), strRelease2, str2);
        this.c = jNativeCreate;
        nativeSetResourceFetcher(jNativeCreate, resourceFetcher);
        nativeSetPrepareListener(this.c, prepareListener);
        nativeSetReporter(this.c, this.b);
    }
}
