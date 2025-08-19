package kotlin.jvm.internal;

import X.AbstractC770040U2l;
import X.C0RC2;
import X.C0U4F;
import X.C772280UBb;
import android.content.Intent;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS9S1500000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1500000_18 aLambdaS9S1500000_18, Object obj) {
        SlideImageTemplateModel slideImageTemplateModel;
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        if (resourceInfo != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS9S1500000_18.l4;
            Intent intent = (Intent) aLambdaS9S1500000_18.l1;
            InfiniComposer infiniComposer = (InfiniComposer) aLambdaS9S1500000_18.l2;
            List list = (List) aLambdaS9S1500000_18.l3;
            String str = aLambdaS9S1500000_18.s0;
            InfiniChosenResultImpl infiniChosenResultImpl = (InfiniChosenResultImpl) aLambdaS9S1500000_18.l5;
            C772280UBb c772280UBb = C772280UBb.LIZLLL;
            c772280UBb.LIZ = resourceInfo.getResourcePath();
            c772280UBb.LIZIZ = resourceInfo.getResouceMap();
            if (shortVideoContext != null) {
                SlideImageTemplateModel slideImageTemplateModel2 = new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null);
                slideImageTemplateModel2.setTemplateStr(str);
                slideImageTemplateModel2.setModelStr(resourceInfo.getTemplateModel());
                slideImageTemplateModel2.setTempDir(resourceInfo.getResourcePath());
                slideImageTemplateModel2.setResourceMap(resourceInfo.getResouceMap());
                slideImageTemplateModel2.setUseImageTemplate(true);
                shortVideoContext.h = slideImageTemplateModel2;
            }
            if (intent.hasExtra("image_template_id") && shortVideoContext != null && (slideImageTemplateModel = shortVideoContext.h) != null) {
                slideImageTemplateModel.setTemplateId(intent.getStringExtra("image_template_id"));
            }
            ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).imageTemplate(new ALambdaS902S0100000_18(shortVideoContext, 2));
            C0RC2.LIZ(intent, infiniComposer, shortVideoContext, list);
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS135S0400000_16(infiniChosenResultImpl, infiniComposer, shortVideoContext, intent, 0));
        } else {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS135S0400000_16((InfiniChosenResultImpl) aLambdaS9S1500000_18.l5, (InfiniComposer) aLambdaS9S1500000_18.l2, (ShortVideoContext) aLambdaS9S1500000_18.l4, (Intent) aLambdaS9S1500000_18.l1, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1500000_18 aLambdaS9S1500000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS9S1500000_18.s0);
        creativeMobEvent.appendParam("tag_id", ((C0U4F) aLambdaS9S1500000_18.l2).LIZ.getCid());
        creativeMobEvent.appendParam("inspiration_id", ((C0U4F) aLambdaS9S1500000_18.l2).LIZ.inspireId);
        creativeMobEvent.appendParam("tag_source", ((C0U4F) aLambdaS9S1500000_18.l2).LJII);
        creativeMobEvent.appendParam("tag_content", ((C0U4F) aLambdaS9S1500000_18.l2).LIZ.challengeName);
        creativeMobEvent.appendParam("rank", ((Integer) aLambdaS9S1500000_18.l3).toString());
        creativeMobEvent.appendParam("creation_id", ((HashTagMobHelper) aLambdaS9S1500000_18.l5).a);
        AbstractC770040U2l abstractC770040U2l = ((HashTagMobHelper) aLambdaS9S1500000_18.l5).e;
        if (abstractC770040U2l != null) {
            str = abstractC770040U2l.b;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str);
        String str2 = ((HashTagMobHelper) aLambdaS9S1500000_18.l5).g;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("content_understanding_key", str2);
        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) aLambdaS9S1500000_18.l5;
        EditReportModel editReportModel = (EditReportModel) aLambdaS9S1500000_18.l1;
        Integer num = (Integer) aLambdaS9S1500000_18.l4;
        hashTagMobHelper.getClass();
        HashTagMobHelper.Yk1(creativeMobEvent, editReportModel, num);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1500000_18(String str, C0U4F c0u4f, Integer num, HashTagMobHelper hashTagMobHelper, EditReportModel editReportModel, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0u4f;
        this.l3 = num;
        this.l5 = hashTagMobHelper;
        this.l1 = editReportModel;
        this.l4 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S1500000_18(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Intent intent, InfiniComposer infiniComposer, List<MyMediaModel> list, String str, InfiniChosenResultImpl infiniChosenResultImpl) {
        super(1);
        this.$t = infiniChosenResultImpl;
        this.l4 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.l2 = intent;
        this.l3 = infiniComposer;
        this.s0 = list;
        this.l5 = str;
    }
}
