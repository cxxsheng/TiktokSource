package kotlin.jvm.internal;

import X.C0KF8;
import X.C1088560eKB;
import X.C2268221DjV;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.share_story.new_arch.task.WaitClickShareTask;
import com.ss.android.ugc.dynamic.api.DynamicRecordServiceImpl;
import com.ss.android.ugc.dynamic.network.BaseResponse;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import com.ss.android.ugc.dynamic.utils.StatusCodeException;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.base.TextExtra;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS17S2200000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        Text text = (Text) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS17S2200000_12.s0);
        ((WaitClickShareTask) aLambdaS17S2200000_12.l3).LIZLLL(aLambdaS17S2200000_12.s1, (List) aLambdaS17S2200000_12.l2, text);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        publishConfig.text(new ALambdaS17S2200000_12(aLambdaS17S2200000_12.s0, (String) aLambdaS17S2200000_12.l3, (WaitClickShareTask) aLambdaS17S2200000_12.s1, (String) aLambdaS17S2200000_12.l2, (List<? extends TextExtra>) 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        Text text = (Text) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS17S2200000_12.s0);
        ((WaitClickShareTask) aLambdaS17S2200000_12.l3).LIZLLL(aLambdaS17S2200000_12.s1, (List) aLambdaS17S2200000_12.l2, text);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS17S2200000_12.s0, 67)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C0KF8) aLambdaS17S2200000_12.l3, 345)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS137S1100000_12((Function0) aLambdaS17S2200000_12.l2, (Function0<Unit>) aLambdaS17S2200000_12.s1, (String) 25)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay((String) ((Ref.ObjectRef) aLambdaS17S2200000_12.l2).element);
        bizData.setEnterFrom(((C1088560eKB) aLambdaS17S2200000_12.l3).b);
        bizData.setCreationId(aLambdaS17S2200000_12.s0);
        bizData.setEnterMethod(aLambdaS17S2200000_12.s1);
        bizData.mainShoot(new ALambdaS896S0100000_12((C1088560eKB) aLambdaS17S2200000_12.l3, 738));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        List<Effect> effects;
        Integer numValueOf;
        CategoryEffectModel categoryEffects;
        CategoryPageModel categoryPageModel = (CategoryPageModel) obj;
        if (categoryPageModel != null && (categoryEffects = categoryPageModel.getCategoryEffects()) != null) {
            effects = categoryEffects.getEffects();
            if (effects != null && effects.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "fetchData categoryEffects?.isEmpty() fetchFromCache", null);
                Lazy lazy = ImSocialEffectFetcher.LIZ;
                IEffectFetchService iEffectFetchService = (IEffectFetchService) aLambdaS17S2200000_12.l3;
                String str = aLambdaS17S2200000_12.s1;
                String str2 = aLambdaS17S2200000_12.s0;
                final Function1 function1 = (Function1) aLambdaS17S2200000_12.l2;
                ImSocialEffectFetcher.LIZ(iEffectFetchService, str, str2, new Function1<CategoryPageModel, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher$fetchData$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CategoryPageModel categoryPageModel2) {
                        function1.invoke(new Pair<>(categoryPageModel2, Boolean.TRUE));
                        return Unit.INSTANCE;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        effects = null;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchData fetchCategoryEffect suc size ");
        if (effects != null) {
            numValueOf = Integer.valueOf(effects.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((Function1) aLambdaS17S2200000_12.l2).invoke(new Pair(categoryPageModel, Boolean.FALSE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setFrom(ComposerFrom.MINI_GALE_BASE_LIB_DEPEND_2);
        editor.basic(new ALambdaS137S1100000_12((Ref.ObjectRef) aLambdaS17S2200000_12.l2, (Ref.ObjectRef<String>) aLambdaS17S2200000_12.s0, (String) 58));
        editor.music(new ALambdaS63S1000000_12(aLambdaS17S2200000_12.s1, 109));
        editor.images(new ALambdaS896S0100000_12((ArrayList) aLambdaS17S2200000_12.l3, (ArrayList<Memento>) 588));
        editor.uiConfig(new ALambdaS101S1000000_53(aLambdaS17S2200000_12.s1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS17S2200000_12 aLambdaS17S2200000_12, Object obj) throws StatusCodeException {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.getCode() == 0) {
            DynamicToolsHelperKt.LJ(0, aLambdaS17S2200000_12.s0, baseResponse.getMessage());
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), baseResponse.getData());
            DynamicRecordServiceImpl dynamicRecordServiceImpl = (DynamicRecordServiceImpl) aLambdaS17S2200000_12.l3;
            String str = aLambdaS17S2200000_12.s0;
            Intrinsics.checkNotNull(json);
            ((Keva) dynamicRecordServiceImpl.LIZ.getValue()).storeString(str, json);
            Keva keva = (Keva) dynamicRecordServiceImpl.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-time");
            keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
            Function1 function1 = (Function1) aLambdaS17S2200000_12.l2;
            Bundle bundle = new Bundle();
            String str2 = aLambdaS17S2200000_12.s0;
            String str3 = aLambdaS17S2200000_12.s1;
            bundle.putString("dynamic_record_activity_info", json);
            bundle.putString("dynamic_record_activity_id", str2);
            bundle.putString("dynamic_record_schema_mode_id", str3);
            function1.invoke(bundle);
            return Unit.INSTANCE;
        }
        int code = baseResponse.getCode();
        String message = baseResponse.getMessage();
        if (message == null) {
            message = "empty message";
        }
        throw new StatusCodeException(code, message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(IEffectFetchService iEffectFetchService, IEffectFetchService iEffectFetchService2, String str, String str2, Function1<? super Pair<? extends CategoryPageModel, Boolean>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = iEffectFetchService;
        this.s1 = iEffectFetchService2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(String str, String str2, DynamicRecordServiceImpl dynamicRecordServiceImpl, Function1<? super Bundle, Unit> function1, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = dynamicRecordServiceImpl;
        this.s1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2, ArrayList<String> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = objectRef;
        this.s0 = objectRef2;
        this.s1 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(String str, String str2, C0KF8 c0kf8, Function0<Unit> function0, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = c0kf8;
        this.s1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, C1088560eKB c1088560eKB, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.s0 = c1088560eKB;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S2200000_12(String str, String str2, WaitClickShareTask waitClickShareTask, String str3, List<? extends TextExtra> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l3 = str2;
        this.s1 = waitClickShareTask;
        this.l2 = str3;
    }
}
