package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1748630vUo;
import X.C18I2;
import X.C2325511Fti;
import X.C965800b8B;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.bridge.ImSaveBase64DataToClientAndUploadMethod;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetIgnoreCheckSettings;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ALambdaS42S0500000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0500000_44 aLambdaS42S0500000_44, Object obj) {
        Object objCreateFailure;
        C965800b8B c965800b8B = (C965800b8B) obj;
        String str = "";
        if (c965800b8B == null) {
            ((Ref.IntRef) aLambdaS42S0500000_44.l1).element = 10001;
            ((Ref.ObjectRef) aLambdaS42S0500000_44.l3).element = "";
            ((C2325511Fti) aLambdaS42S0500000_44.l0).LIZLLL(10001, "");
        } else {
            Keva keva = ((ShoppingGuideViewModel) aLambdaS42S0500000_44.l4).f;
            try {
                objCreateFailure = DataUtil.LIZIZ().toJson(c965800b8B);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.vie1.ShoppingGuideViewModel$init$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (keva != null && objCreateFailure != null) {
                String data = (String) objCreateFailure;
                Intrinsics.checkNotNullParameter(data, "data");
                keva.storeString("commerce_key_llm_homepage_static_data", data);
            }
            ((ShoppingGuideViewModel) aLambdaS42S0500000_44.l4).dl1((Context) aLambdaS42S0500000_44.l2, c965800b8B);
            ((C2325511Fti) aLambdaS42S0500000_44.l0).LIZ("", "log_id");
            ((Ref.IntRef) aLambdaS42S0500000_44.l1).element = c965800b8B.LIZJ();
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS42S0500000_44.l3;
            String strLIZLLL = c965800b8B.LIZLLL();
            T t2 = str;
            if (strLIZLLL != null) {
                t2 = strLIZLLL;
            }
            objectRef.element = t2;
            ((C2325511Fti) aLambdaS42S0500000_44.l0).LIZLLL(((Ref.IntRef) aLambdaS42S0500000_44.l1).element, (String) ((Ref.ObjectRef) aLambdaS42S0500000_44.l3).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0500000_44 aLambdaS42S0500000_44, Object obj) {
        String conversationId;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI((Long) aLambdaS42S0500000_44.l1);
            if (conversationLJI != null && (conversationId = conversationLJI.getConversationId()) != null) {
                ImStreakPetWidgetManager.LIZ.getClass();
                ImStreakPetWidgetManager.LJIIL(conversationId, true);
                if (((C1748630vUo) IMStreakPetWidgetIgnoreCheckSettings.LIZIZ.getValue()).LIZ()) {
                    StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                    AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(ReportExperiment.MASK_REPORT);
                    streakDataFinder.getClass();
                    StreakDataFinder.LIZLLL(conversationId, aFLambdaS381S0000000_23, false);
                }
            }
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS42S0500000_44.l0;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C18I2.class);
            EncryptUrlModel encryptUrlModel = (EncryptUrlModel) aLambdaS42S0500000_44.l3;
            EncryptUrlModel encryptUrlModel2 = (EncryptUrlModel) aLambdaS42S0500000_44.l2;
            C18I2 c18i2 = (C18I2) xBaseModelCreateModel;
            String[] strArr = new String[2];
            String oid = encryptUrlModel.getOid();
            if (oid == null) {
                oid = "";
            }
            strArr[0] = oid;
            String oid2 = encryptUrlModel2.getOid();
            if (oid2 == null) {
                oid2 = "";
            }
            strArr[1] = oid2;
            c18i2.setUriList(CollectionsKt__CollectionsKt.listOf((Object[]) strArr));
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            ((ImSaveBase64DataToClientAndUploadMethod) aLambdaS42S0500000_44.l4).getClass();
            ImSaveBase64DataToClientAndUploadMethod.LIZLLL(6, "");
        } else {
            ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod = (ImSaveBase64DataToClientAndUploadMethod) aLambdaS42S0500000_44.l4;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload error ");
            sb.append(baseResponse);
            String strRelease = StringBuilderCache.release(sb);
            imSaveBase64DataToClientAndUploadMethod.getClass();
            ImSaveBase64DataToClientAndUploadMethod.LIZLLL(5, strRelease);
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS42S0500000_44.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("upload error ");
            sb2.append(baseResponse);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0500000_44(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.ObjectRef<String> objectRef, C2325511Fti c2325511Fti, ShoppingGuideViewModel shoppingGuideViewModel, Context context) {
        super(1);
        this.$t = context;
        this.l1 = intRef;
        this.l3 = intRef2;
        this.l0 = objectRef;
        this.l4 = c2325511Fti;
        this.l2 = shoppingGuideViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0500000_44(Long l, Long l2, CompletionBlock<C18I2> completionBlock, ImSaveBase64DataToClientAndUploadMethod imSaveBase64DataToClientAndUploadMethod, EncryptUrlModel encryptUrlModel, EncryptUrlModel encryptUrlModel2) {
        super(1);
        this.$t = encryptUrlModel2;
        this.l1 = l;
        this.l0 = l2;
        this.l4 = completionBlock;
        this.l3 = imSaveBase64DataToClientAndUploadMethod;
        this.l2 = encryptUrlModel;
    }
}
