package kotlin.jvm.internal;

import X.C1111104Gc;
import X.C1244540iNl;
import X.C829390WYs;
import X.C832980WfF;
import X.C997880bxv;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.CompleteLayerShow;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS9S0120000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0120000_20 aLambdaS9S0120000_20, Object obj) {
        boolean zIsSpeedPanelShow;
        PlayerLayerVisibilityState setState = (PlayerLayerVisibilityState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        CompleteLayerShow completeLayerShow = new CompleteLayerShow(aLambdaS9S0120000_20.z2, aLambdaS9S0120000_20.z1, (LessonState) aLambdaS9S0120000_20.l0);
        boolean zIsResolutionPanelShow = false;
        if (aLambdaS9S0120000_20.z2) {
            zIsSpeedPanelShow = false;
        } else {
            zIsSpeedPanelShow = setState.isSpeedPanelShow();
        }
        if (!aLambdaS9S0120000_20.z2) {
            zIsResolutionPanelShow = setState.isResolutionPanelShow();
        }
        return setState.copy(zIsSpeedPanelShow, zIsResolutionPanelShow, completeLayerShow);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0120000_20 aLambdaS9S0120000_20, Object obj) {
        boolean z;
        float f;
        LessonTrialType lessonTrialType;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS9S0120000_20.z1 && (lessonTrialType = (LessonTrialType) aLambdaS9S0120000_20.l0) != null && lessonTrialType.disallowTrial()) {
            z = true;
        } else {
            z = false;
        }
        C829390WYs.LIZIZ(it, !z);
        if (aLambdaS9S0120000_20.z2) {
            f = 0.24f;
        } else {
            f = 0.12f;
        }
        it.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S0120000_20 aLambdaS9S0120000_20, Object obj) {
        Double d;
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct = (NearbyVideoAttribute.GrouponTextStruct) aLambdaS9S0120000_20.l0;
        String str = null;
        if (grouponTextStruct != null) {
            d = grouponTextStruct.c;
            str = grouponTextStruct.b;
        } else {
            d = null;
        }
        Integer numLIZLLL = C997880bxv.LIZLLL(d, str);
        if (numLIZLLL != null) {
            textView.setTextColor(numLIZLLL.intValue());
        }
        Boolean bool = ((NearbyVideoAttribute.GrouponTextStruct) aLambdaS9S0120000_20.l0).d;
        if (bool != null) {
            textView.setTypeface(Typeface.defaultFromStyle(bool.booleanValue() ? 1 : 0));
        }
        Integer num = ((NearbyVideoAttribute.GrouponTextStruct) aLambdaS9S0120000_20.l0).e;
        if (num != null) {
            boolean z = aLambdaS9S0120000_20.z1;
            boolean z2 = aLambdaS9S0120000_20.z2;
            int iIntValue = num.intValue();
            if (z && iIntValue > 0) {
                if (z2) {
                    C1111104Gc.LIZJ(textView, iIntValue);
                } else {
                    textView.setTextSize(1, iIntValue);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S0120000_20 aLambdaS9S0120000_20, Object obj) {
        TimonPipeline timonPipeline = (TimonPipeline) obj;
        TimonPipeline.addSystem$default(timonPipeline, new TimonSystem() { // from class: X.0WfR
            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return "ScenePermissionSystem";
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:114:0x022c A[Catch: Exception -> 0x02b9, TryCatch #2 {Exception -> 0x02b9, blocks: (B:5:0x000c, B:8:0x0019, B:10:0x001d, B:12:0x0023, B:13:0x0027, B:18:0x0037, B:22:0x0052, B:26:0x008b, B:29:0x0096, B:31:0x009a, B:32:0x009c, B:34:0x00a0, B:57:0x00f0, B:59:0x00f9, B:61:0x0101, B:63:0x0105, B:64:0x011d, B:66:0x0122, B:68:0x0128, B:69:0x0140, B:71:0x014c, B:73:0x0177, B:74:0x017e, B:75:0x017f, B:76:0x0184, B:56:0x00e6, B:77:0x0185, B:81:0x01be, B:84:0x01c9, B:86:0x01cd, B:87:0x01cf, B:89:0x01d3, B:112:0x0223, B:114:0x022c, B:116:0x0234, B:118:0x0238, B:119:0x0250, B:121:0x0255, B:123:0x025b, B:124:0x0273, B:126:0x027f, B:128:0x02aa, B:129:0x02b1, B:130:0x02b2, B:131:0x02b7, B:111:0x0219), top: B:140:0x000c }] */
            /* JADX WARN: Removed duplicated region for block: B:130:0x02b2 A[Catch: Exception -> 0x02b9, TryCatch #2 {Exception -> 0x02b9, blocks: (B:5:0x000c, B:8:0x0019, B:10:0x001d, B:12:0x0023, B:13:0x0027, B:18:0x0037, B:22:0x0052, B:26:0x008b, B:29:0x0096, B:31:0x009a, B:32:0x009c, B:34:0x00a0, B:57:0x00f0, B:59:0x00f9, B:61:0x0101, B:63:0x0105, B:64:0x011d, B:66:0x0122, B:68:0x0128, B:69:0x0140, B:71:0x014c, B:73:0x0177, B:74:0x017e, B:75:0x017f, B:76:0x0184, B:56:0x00e6, B:77:0x0185, B:81:0x01be, B:84:0x01c9, B:86:0x01cd, B:87:0x01cf, B:89:0x01d3, B:112:0x0223, B:114:0x022c, B:116:0x0234, B:118:0x0238, B:119:0x0250, B:121:0x0255, B:123:0x025b, B:124:0x0273, B:126:0x027f, B:128:0x02aa, B:129:0x02b1, B:130:0x02b2, B:131:0x02b7, B:111:0x0219), top: B:140:0x000c }] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00f9 A[Catch: Exception -> 0x02b9, TryCatch #2 {Exception -> 0x02b9, blocks: (B:5:0x000c, B:8:0x0019, B:10:0x001d, B:12:0x0023, B:13:0x0027, B:18:0x0037, B:22:0x0052, B:26:0x008b, B:29:0x0096, B:31:0x009a, B:32:0x009c, B:34:0x00a0, B:57:0x00f0, B:59:0x00f9, B:61:0x0101, B:63:0x0105, B:64:0x011d, B:66:0x0122, B:68:0x0128, B:69:0x0140, B:71:0x014c, B:73:0x0177, B:74:0x017e, B:75:0x017f, B:76:0x0184, B:56:0x00e6, B:77:0x0185, B:81:0x01be, B:84:0x01c9, B:86:0x01cd, B:87:0x01cf, B:89:0x01d3, B:112:0x0223, B:114:0x022c, B:116:0x0234, B:118:0x0238, B:119:0x0250, B:121:0x0255, B:123:0x025b, B:124:0x0273, B:126:0x027f, B:128:0x02aa, B:129:0x02b1, B:130:0x02b2, B:131:0x02b7, B:111:0x0219), top: B:140:0x000c }] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x017f A[Catch: Exception -> 0x02b9, TryCatch #2 {Exception -> 0x02b9, blocks: (B:5:0x000c, B:8:0x0019, B:10:0x001d, B:12:0x0023, B:13:0x0027, B:18:0x0037, B:22:0x0052, B:26:0x008b, B:29:0x0096, B:31:0x009a, B:32:0x009c, B:34:0x00a0, B:57:0x00f0, B:59:0x00f9, B:61:0x0101, B:63:0x0105, B:64:0x011d, B:66:0x0122, B:68:0x0128, B:69:0x0140, B:71:0x014c, B:73:0x0177, B:74:0x017e, B:75:0x017f, B:76:0x0184, B:56:0x00e6, B:77:0x0185, B:81:0x01be, B:84:0x01c9, B:86:0x01cd, B:87:0x01cf, B:89:0x01d3, B:112:0x0223, B:114:0x022c, B:116:0x0234, B:118:0x0238, B:119:0x0250, B:121:0x0255, B:123:0x025b, B:124:0x0273, B:126:0x027f, B:128:0x02aa, B:129:0x02b1, B:130:0x02b2, B:131:0x02b7, B:111:0x0219), top: B:140:0x000c }] */
            /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v24, types: [java.util.List] */
            @Override // com.bytedance.timon.pipeline.TimonSystem
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r19) {
                /*
                    Method dump skipped, instructions count: 714
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C833100WfR.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
            }
        }, "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        if (!C1244540iNl.LIZ) {
            if (C832980WfF.LIZ) {
                TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new PermissionStatusSystem(aLambdaS9S0120000_20.z2), "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
            } else if (aLambdaS9S0120000_20.z2) {
                TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new PermissionStatusSystem(true), "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
            }
        }
        if (aLambdaS9S0120000_20.z1) {
            TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new PermissionVerifySystem(), "SkipFilter", false, (Function0) null, 12, (Object) null);
            final Context context = (Context) aLambdaS9S0120000_20.l0;
            TimonPipeline.addSystem$default(timonPipeline, new TimonSystem(context) { // from class: X.0WfV
                public static final ArrayList<Integer> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(240004, 240017, 240018, 240019);
                public static final String LIZJ = "media";
                public final Context LIZ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "StorageApiFuseSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                {
                    this.LIZ = context;
                }

                /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
                
                    if (androidx.core.content.ContextCompat.checkSelfPermission(r10.LIZ, "android.permission.READ_EXTERNAL_STORAGE") != 0) goto L44;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v3, types: [org.json.JSONObject] */
                /* JADX WARN: Type inference failed for: r7v0 */
                /* JADX WARN: Type inference failed for: r7v1, types: [int] */
                /* JADX WARN: Type inference failed for: r7v3 */
                @Override // com.bytedance.timon.pipeline.TimonSystem
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r11) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 260
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C833140WfV.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
                }
            }, "SkipFilter", false, (Function0) null, 12, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0120000_20(boolean z, boolean z2, LessonState lessonState, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z1 = z2;
        this.l0 = lessonState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0120000_20(boolean z, boolean z2, Context context, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z1 = z2;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0120000_20(boolean z, LessonTrialType lessonTrialType, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = lessonTrialType;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0120000_20(NearbyVideoAttribute.GrouponTextStruct grouponTextStruct, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = grouponTextStruct;
        this.z1 = z;
        this.z2 = z2;
    }
}
