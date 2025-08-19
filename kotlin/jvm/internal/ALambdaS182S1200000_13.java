package kotlin.jvm.internal;

import X.C0G0H;
import X.C0MHB;
import X.C0MHN;
import X.C319320CWx;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS182S1200000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS182S1200000_13 aLambdaS182S1200000_13, Object obj, Object obj2) {
        Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> cacheResponseTriple;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function0<Unit> callback = (Function0) obj2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS182S1200000_13.l2;
        String str = aLambdaS182S1200000_13.s0;
        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = (IMNewShootTogetherDetailDialog) ((Ref.ObjectRef) aLambdaS182S1200000_13.l1).element;
        if (iMNewShootTogetherDetailDialog != null) {
            cacheResponseTriple = iMNewShootTogetherDetailDialog.getCacheResponseTriple();
        } else {
            cacheResponseTriple = null;
        }
        newShootTogetherCellUI.joinShoot(zBooleanValue, callback, str, cacheResponseTriple);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS182S1200000_13 aLambdaS182S1200000_13, Object obj, Object obj2) {
        Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> cacheResponseTriple;
        FragmentActivity fragmentActivity;
        ShootTogetherContent shootTogetherContent;
        Long lValueOf;
        NewShootTogetherContent newShootTogetherContent;
        Integer mixPhotosStatus;
        String mixStyle;
        String loraTaskId;
        String styleType;
        Long playID;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function0 callback = (Function0) obj2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        NewShootTogetherViewHolder newShootTogetherViewHolder = (NewShootTogetherViewHolder) aLambdaS182S1200000_13.l2;
        String str = aLambdaS182S1200000_13.s0;
        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = (IMNewShootTogetherDetailDialog) ((Ref.ObjectRef) aLambdaS182S1200000_13.l1).element;
        Integer playProgressDenominator = null;
        if (iMNewShootTogetherDetailDialog != null) {
            cacheResponseTriple = iMNewShootTogetherDetailDialog.getCacheResponseTriple();
        } else {
            cacheResponseTriple = null;
        }
        Context context = newShootTogetherViewHolder.itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            T t2 = newShootTogetherViewHolder.v2;
            if (t2 == 0 || (shootTogetherContent = (ShootTogetherContent) t2.LIZIZ) == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "当前合照不可继续参与", null, null, 0, false, null, false, 252, null);
            } else {
                if (shootTogetherContent.getPlayID() != null && ((playID = shootTogetherContent.getPlayID()) == null || playID.longValue() != 0)) {
                    lValueOf = shootTogetherContent.getPlayID();
                } else {
                    lValueOf = Long.valueOf(t2.LIZ.getMsgId());
                }
                Object contentObj = t2.LIZ.getContentObj();
                if (contentObj instanceof NewShootTogetherContent) {
                    newShootTogetherContent = (NewShootTogetherContent) contentObj;
                } else {
                    newShootTogetherContent = null;
                }
                int iLIZ = 1;
                boolean zIsSupportMultiLoraPortraitManager = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isSupportMultiLoraPortraitManager();
                if (zBooleanValue && !zIsSupportMultiLoraPortraitManager) {
                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rejoin failed, supportMultiLora = ");
                    sb.append(zIsSupportMultiLoraPortraitManager);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
                if (newShootTogetherContent != null && (mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus()) != null && mixPhotosStatus.intValue() == 0) {
                    C0MHB c0mhb = new C0MHB(fragmentActivity);
                    c0mhb.LIZIZ = "chat";
                    c0mhb.LIZJ = "click_group_photo_card";
                    c0mhb.LJ = t2.LIZ.getConversationId();
                    AIGroupItem aIGroupItem = new AIGroupItem();
                    aIGroupItem.setStyleId(String.valueOf(shootTogetherContent.getMixStyle()));
                    Integer playProgressDenominator2 = shootTogetherContent.getPlayProgressDenominator();
                    if (playProgressDenominator2 != null) {
                        aIGroupItem.setMemberCount(playProgressDenominator2.intValue());
                    }
                    StyleInfo styleInfo = shootTogetherContent.getStyleInfo();
                    if (styleInfo != null && (styleType = styleInfo.getStyleType()) != null) {
                        iLIZ = C0G0H.LIZ(styleType);
                    }
                    aIGroupItem.setType(iLIZ);
                    c0mhb.LJFF = aIGroupItem;
                    if (cacheResponseTriple != null) {
                        AiPortraitModelListResponse third = cacheResponseTriple.getThird();
                        if (third != null) {
                            c0mhb.LJIILLIIL.put("lora_model_list_info", third);
                        }
                        AiPortraitModelStruct first = cacheResponseTriple.getFirst();
                        if (first != null) {
                            c0mhb.LJIILLIIL.put("lora_default_model_info", first);
                        }
                    }
                    if (str != null) {
                        c0mhb.LIZLLL = str;
                    }
                    c0mhb.LJIIJJI = lValueOf;
                    if (newShootTogetherContent != null) {
                        mixStyle = newShootTogetherContent.getMixStyle();
                    } else {
                        mixStyle = null;
                    }
                    c0mhb.LJIILIIL = mixStyle;
                    if (newShootTogetherContent != null) {
                        loraTaskId = newShootTogetherContent.getLoraTaskId();
                    } else {
                        loraTaskId = null;
                    }
                    c0mhb.LJIIIIZZ = loraTaskId;
                    if (newShootTogetherContent != null) {
                        playProgressDenominator = newShootTogetherContent.getPlayProgressDenominator();
                    }
                    c0mhb.LJIIL = playProgressDenominator;
                    new C0MHN(c0mhb, new C319320CWx(zBooleanValue, callback)).LIZLLL();
                } else {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "当前合照不可继续参与", null, null, 0, false, null, false, 252, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS182S1200000_13(NewShootTogetherViewHolder newShootTogetherViewHolder, NewShootTogetherViewHolder newShootTogetherViewHolder2, String str, Ref.ObjectRef<IMNewShootTogetherDetailDialog> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l2 = newShootTogetherViewHolder;
        this.s0 = newShootTogetherViewHolder2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS182S1200000_13(NewShootTogetherCellUI newShootTogetherCellUI, NewShootTogetherCellUI newShootTogetherCellUI2, String str, Ref.ObjectRef<IMNewShootTogetherDetailDialog> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l2 = newShootTogetherCellUI;
        this.s0 = newShootTogetherCellUI2;
        this.l1 = str;
    }
}
