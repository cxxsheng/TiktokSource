package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ALambdaS0S2100200_47 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public long j4;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2100200_47 aLambdaS0S2100200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S2100200_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS0S2100200_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pdfCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#pdfCreatedSuc ");
            sb2.append(aLambdaS0S2100200_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S2100200_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_pdf_create_");
            sb3.append(aLambdaS0S2100200_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S2100200_47.j4;
            preloadLineItem.getOrCreateParams().put("pdf_duration", aLambdaS0S2100200_47.j3);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S2100200_47.l2, aLambdaS0S2100200_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2100200_47 aLambdaS0S2100200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S2100200_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS0S2100200_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pfCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#pfCreatedSuc ");
            sb2.append(aLambdaS0S2100200_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S2100200_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_pf_create_");
            sb3.append(aLambdaS0S2100200_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S2100200_47.j4;
            preloadLineItem.getOrCreateParams().put("page_frame_duration", aLambdaS0S2100200_47.j3);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S2100200_47.l2, aLambdaS0S2100200_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2100200_47 aLambdaS0S2100200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S2100200_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS0S2100200_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadClassSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadClassSuc ");
            sb2.append(aLambdaS0S2100200_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S2100200_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_preload_class_");
            sb3.append(aLambdaS0S2100200_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S2100200_47.j4;
            preloadLineItem.getOrCreateParams().put("class_duration", aLambdaS0S2100200_47.j3);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S2100200_47.l2, aLambdaS0S2100200_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S2100200_47 aLambdaS0S2100200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S2100200_47.s1);
        boolean z = false;
        if (preloadLineData == null) {
            String str = aLambdaS0S2100200_47.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadPluginReady no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadPluginReady preloadId:");
            sb2.append(aLambdaS0S2100200_47.s1);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            PreloadLineItem preloadLineItem = new PreloadLineItem("ev_plugin_ready", PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S2100200_47.j4;
            if (aLambdaS0S2100200_47.j3 < 0) {
                z = true;
            }
            preloadLineItem.isLowValue = z;
            preloadLineItem.getOrCreateParams().put("plugin_ready_dur", aLambdaS0S2100200_47.j3);
            preloadLineItem.getOrCreateCommon().put("plugin_name", aLambdaS0S2100200_47.s0);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S2100200_47.l2, aLambdaS0S2100200_47.s1, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S2100200_47 aLambdaS0S2100200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S2100200_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS0S2100200_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#videoEngineCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#videoEngineCreatedSuc ");
            sb2.append(aLambdaS0S2100200_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S2100200_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_video_engine_create_");
            sb3.append(aLambdaS0S2100200_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S2100200_47.j3;
            preloadLineItem.getOrCreateParams().put("video_engine_duration", aLambdaS0S2100200_47.j4);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S2100200_47.l2, aLambdaS0S2100200_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2100200_47(String str, long j, long j2, String str2, PreloadTimelineProviderImpl preloadTimelineProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.j4 = j;
        this.j3 = j2;
        this.s0 = str2;
        this.l2 = preloadTimelineProviderImpl;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S2100200_47(java.lang.String r3, java.lang.String r4, long r5, long r7, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl r9, int r10) {
        /*
            r2 = this;
            r2.$t = r10
            switch(r10) {
                case 0: goto L15;
                case 1: goto L15;
                case 2: goto L15;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.j3 = r5
            r1.j4 = r7
            r1.l2 = r9
            r0 = 0
        L11:
            r1.<init>(r0)
            return
        L15:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.j4 = r5
            r1.j3 = r7
            r1.l2 = r9
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S2100200_47.<init>(java.lang.String, java.lang.String, long, long, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl, int):void");
    }
}
