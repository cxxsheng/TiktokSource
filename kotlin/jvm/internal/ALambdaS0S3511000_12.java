package kotlin.jvm.internal;

import X.C0LEF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS0S3511000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i9;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public boolean z8;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3511000_12 aLambdaS0S3511000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS0S3511000_12(aLambdaS0S3511000_12.s2, aLambdaS0S3511000_12.s1, aLambdaS0S3511000_12.i9, (Integer) aLambdaS0S3511000_12.l3, (Integer) aLambdaS0S3511000_12.l4, (MusicModel) aLambdaS0S3511000_12.l6, (C0LEF) aLambdaS0S3511000_12.l5, (Ref.ObjectRef) aLambdaS0S3511000_12.l7, aLambdaS0S3511000_12.s0, aLambdaS0S3511000_12.z8, 0));
        infiniEditor.music(new ALambdaS896S0100000_12((MusicModel) aLambdaS0S3511000_12.l6, 876));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3511000_12 aLambdaS0S3511000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS0S3511000_12.s1, 149));
        final int i = aLambdaS0S3511000_12.i9;
        final Integer num = (Integer) aLambdaS0S3511000_12.l3;
        final Integer num2 = (Integer) aLambdaS0S3511000_12.l4;
        final MusicModel musicModel = (MusicModel) aLambdaS0S3511000_12.l6;
        final C0LEF c0lef = (C0LEF) aLambdaS0S3511000_12.l5;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS0S3511000_12.l7;
        instance.canvas(new Function1<EditorCanvasConfigDSL, Unit>() { // from class: com.ss.android.ugc.aweme.social.music.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String[]] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EditorCanvasConfigDSL editorCanvasConfigDSL) {
                String topColor;
                String strLJI;
                EditorCanvasConfigDSL canvas = editorCanvasConfigDSL;
                Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
                canvas.setDuration(Integer.valueOf(i));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(num);
                canvas.setTopColor(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(num2);
                canvas.setBottomColor(StringBuilderCache.release(sb2));
                if (musicModel.isPgc()) {
                    try {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c0lef.LJI(musicModel.getLunaColor())));
                        canvas.setTopColor(StringBuilderCache.release(sb3));
                        canvas.setBottomColor(canvas.getTopColor());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1$2$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(e, "startShareMusic parse luna background color failed");
                    }
                } else {
                    Integer num3 = num;
                    if (num3 != null) {
                        Ref.ObjectRef<String[]> objectRef2 = objectRef;
                        C0LEF c0lef2 = c0lef;
                        num3.intValue();
                        objectRef2.element = c0lef2.LJFF(num3.intValue());
                    }
                    try {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("");
                        String[] strArr = objectRef.element;
                        if (strArr == null || (strLJI = (String) ArraysKt___ArraysKt.getOrNull(strArr, 0)) == null) {
                            strLJI = c0lef.LJI(musicModel.getLunaColor());
                        }
                        sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJI));
                        topColor = StringBuilderCache.release(sb4);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1$2$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(e2, "startShareMusic parse ugc opt background color failed");
                        topColor = canvas.getTopColor();
                    }
                    canvas.setTopColor(topColor);
                    canvas.setBottomColor(canvas.getTopColor());
                }
                canvas.setGestureSupport(new GestureSupport(true, false, false, false, 1, null, null));
                return Unit.INSTANCE;
            }
        });
        instance.stickers(new ALambdaS1S1311000_12((MusicModel) aLambdaS0S3511000_12.l6, (MusicModel) aLambdaS0S3511000_12.s0, (String) aLambdaS0S3511000_12.z8, (boolean) aLambdaS0S3511000_12.l5, (C0LEF) aLambdaS0S3511000_12.l7, (Ref.ObjectRef<String[]>) aLambdaS0S3511000_12.i9, 2));
        try {
            String str = aLambdaS0S3511000_12.s2;
            if (str != null && StringUtilsKt.isNonNullOrEmpty(str)) {
                instance.interactInfo(new ALambdaS137S1100000_12(aLambdaS0S3511000_12.s1, new JSONObject(aLambdaS0S3511000_12.s2), 87));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3511000_12(String str, String str2, String str3, int i, Integer num, Integer num2, MusicModel musicModel, C0LEF c0lef, Ref.ObjectRef<String[]> objectRef, String str4, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.s2 = str;
        this.s1 = str2;
        this.i9 = str3;
        this.l3 = i;
        this.l4 = num;
        this.l6 = num2;
        this.l5 = musicModel;
        this.l7 = c0lef;
        this.s0 = objectRef;
        this.z8 = str4;
    }
}
