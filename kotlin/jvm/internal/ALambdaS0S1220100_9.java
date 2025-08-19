package kotlin.jvm.internal;

import X.C1098190eZi;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1220100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1220100_9 aLambdaS0S1220100_9, Object obj) {
        String templateId;
        Long type;
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        SlideGenericTemplateModel slideGenericTemplateModel = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        String msg = null;
        if (slideGenericTemplateModel != null) {
            templateId = slideGenericTemplateModel.getTemplateId();
        } else {
            templateId = null;
        }
        creativeMobEvent.appendParam("template_id", templateId);
        SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        if (slideGenericTemplateModel2 != null) {
            type = slideGenericTemplateModel2.getType();
        } else {
            type = null;
        }
        creativeMobEvent.appendParam("template_type", type);
        creativeMobEvent.appendParam("is_cache", Boolean.valueOf(aLambdaS0S1220100_9.z3));
        long jCurrentTimeMillis = 0;
        if (aLambdaS0S1220100_9.j5 > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S1220100_9.j5;
        }
        creativeMobEvent.appendParam("total", jCurrentTimeMillis);
        creativeMobEvent.appendParam("call_from", aLambdaS0S1220100_9.s0);
        SlideGenericTemplateModel slideGenericTemplateModel3 = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        int i = 0;
        if (slideGenericTemplateModel3 != null && slideGenericTemplateModel3.getScene() == GenericTemplateScene.Single.getIndex()) {
            i = 1;
        }
        creativeMobEvent.appendParam("is_multi_content", i ^ 1);
        creativeMobEvent.appendParam("success", aLambdaS0S1220100_9.z4 ? 1 : 0);
        if (!aLambdaS0S1220100_9.z4) {
            NPError nPError = (NPError) aLambdaS0S1220100_9.l1;
            if (nPError != null) {
                numValueOf = Integer.valueOf(nPError.getCode());
            } else {
                numValueOf = null;
            }
            creativeMobEvent.appendParam("error_code", numValueOf);
            NPError nPError2 = (NPError) aLambdaS0S1220100_9.l1;
            if (nPError2 != null) {
                msg = nPError2.getMsg();
            }
            creativeMobEvent.appendParam("error_msg", msg);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverTemplateRestoreHandler GenericTemplate, callFrom: ");
        sb.append(aLambdaS0S1220100_9.s0);
        sb.append(", tools_edit_generic_template_download_perf: ");
        sb.append(creativeMobEvent.builder());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1220100_9 aLambdaS0S1220100_9, Object obj) {
        String templateId;
        Long type;
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        SlideGenericTemplateModel slideGenericTemplateModel = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        String msg = null;
        if (slideGenericTemplateModel != null) {
            templateId = slideGenericTemplateModel.getTemplateId();
        } else {
            templateId = null;
        }
        creativeMobEvent.appendParam("template_id", templateId);
        SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        if (slideGenericTemplateModel2 != null) {
            type = slideGenericTemplateModel2.getType();
        } else {
            type = null;
        }
        creativeMobEvent.appendParam("template_type", type);
        creativeMobEvent.appendParam("is_cache", Boolean.valueOf(aLambdaS0S1220100_9.z3));
        long jCurrentTimeMillis = 0;
        if (aLambdaS0S1220100_9.j5 > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS0S1220100_9.j5;
        }
        creativeMobEvent.appendParam("total", jCurrentTimeMillis);
        creativeMobEvent.appendParam("call_from", aLambdaS0S1220100_9.s0);
        SlideGenericTemplateModel slideGenericTemplateModel3 = (SlideGenericTemplateModel) aLambdaS0S1220100_9.l2;
        int i = 0;
        if (slideGenericTemplateModel3 != null && slideGenericTemplateModel3.getScene() == GenericTemplateScene.Single.getIndex()) {
            i = 1;
        }
        creativeMobEvent.appendParam("is_multi_content", i ^ 1);
        creativeMobEvent.appendParam("success", aLambdaS0S1220100_9.z4 ? 1 : 0);
        if (!aLambdaS0S1220100_9.z4) {
            NPError nPError = (NPError) aLambdaS0S1220100_9.l1;
            if (nPError != null) {
                numValueOf = Integer.valueOf(nPError.getCode());
            } else {
                numValueOf = null;
            }
            creativeMobEvent.appendParam("error_code", numValueOf);
            NPError nPError2 = (NPError) aLambdaS0S1220100_9.l1;
            if (nPError2 != null) {
                msg = nPError2.getMsg();
            }
            creativeMobEvent.appendParam("error_msg", msg);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateRestoreHandler GenericTemplate, callFrom: ");
        sb.append(aLambdaS0S1220100_9.s0);
        sb.append(", tools_edit_generic_template_download_perf: ");
        sb.append(creativeMobEvent.builder());
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1220100_9(SlideGenericTemplateModel slideGenericTemplateModel, boolean z, long j, String str, boolean z2, NPError nPError, int i) {
        super(1);
        this.$t = i;
        this.l2 = slideGenericTemplateModel;
        this.z3 = z;
        this.j5 = j;
        this.s0 = str;
        this.z4 = z2;
        this.l1 = nPError;
    }
}
