package kotlin.jvm.internal;

import X.C1729080uzH;
import X.C1729490uzw;
import X.C1729500uzx;
import X.C1748690vUu;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.PlayPanelMatchParam;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS12S1500000_34 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1500000_34 aLambdaS12S1500000_34, Object obj) {
        HashMap map = (HashMap) aLambdaS12S1500000_34.l1;
        if (map != null && !map.isEmpty()) {
            FeaturePanelDataManager featurePanelDataManager = FeaturePanelDataManager.LIZ;
            FeaturePanelDataManager.LIZIZ((HashMap) aLambdaS12S1500000_34.l1, aLambdaS12S1500000_34.s0, (List) aLambdaS12S1500000_34.l5, (Context) aLambdaS12S1500000_34.l3, (SessionInfo) aLambdaS12S1500000_34.l4, (Function1) aLambdaS12S1500000_34.l2);
        } else {
            IMLog2.LIZJ(IMModuleTag.FeturePanel, "bitmapList is Null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1500000_34 aLambdaS12S1500000_34, Object obj) {
        if (((Boolean) obj).booleanValue() && C1748690vUu.LIZIZ((List) aLambdaS12S1500000_34.l4)) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService().LJJJJJL(0, aLambdaS12S1500000_34.s0, (List) aLambdaS12S1500000_34.l4, true);
            DuxToast.showText((Context) aLambdaS12S1500000_34.l1, R.string.__res_0x7f114343);
            ((FansGroupGuideAfterCreateCellUI) aLambdaS12S1500000_34.l5).logInvite(aLambdaS12S1500000_34.s0, 0, ((List) aLambdaS12S1500000_34.l4).size());
            ((FansGroupGuideAfterCreateCellUI) aLambdaS12S1500000_34.l5).inviteFrequency(aLambdaS12S1500000_34.s0);
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aLambdaS12S1500000_34.l2;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
        } else {
            FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI = (FansGroupGuideAfterCreateCellUI) aLambdaS12S1500000_34.l5;
            fansGroupGuideAfterCreateCellUI.sendInviteCard((Context) aLambdaS12S1500000_34.l1, (List) aLambdaS12S1500000_34.l3, fansGroupGuideAfterCreateCellUI.conversationId);
            DuxToast.showText((Context) aLambdaS12S1500000_34.l1, R.string.__res_0x7f114341);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1500000_34 aLambdaS12S1500000_34, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e("queryBatchAweme error", th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryBatchAweme error, request data:itemList ");
        sb.append((Set) aLambdaS12S1500000_34.l3);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("queryBatchAweme error,  needEmojiId ");
        sb2.append(aLambdaS12S1500000_34.s0);
        sb2.append(" conversationShortId ");
        sb2.append((String) ((Ref.ObjectRef) aLambdaS12S1500000_34.l1).element);
        IMLog.LIZJ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("queryBatchAweme error:detail msg:  message ");
        sb3.append(th.getMessage());
        sb3.append(' ');
        IMLog.LIZJ(StringBuilderCache.release(sb3));
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            boolean z = C1729080uzH.LIZ;
            if (errorCode == 2053) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("queryBatchAweme error:detail msg:  errorCode ");
                sb4.append(apiServerException.getErrorCode());
                sb4.append(' ');
                sb4.append(apiServerException.getErrorMsg());
                IMLog.LIZJ(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("queryBatchAweme error:detail msg:  response ");
                sb5.append(apiServerException.getResponse());
                IMLog.LIZJ(StringBuilderCache.release(sb5));
                ((AwemePreloadHandler) aLambdaS12S1500000_34.l5).LJIIJ("request error.", (List) aLambdaS12S1500000_34.l4, null, null);
            }
        }
        ((AwemePreloadHandler) aLambdaS12S1500000_34.l5).LJIIIZ((List) aLambdaS12S1500000_34.l4);
        Function0 function0 = (Function0) aLambdaS12S1500000_34.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S1500000_34(Set set, Set<C1729500uzx> set2, String str, Ref.ObjectRef<String> objectRef, AwemePreloadHandler awemePreloadHandler, List<C1729490uzw> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = set;
        this.s0 = set2;
        this.l1 = str;
        this.l5 = objectRef;
        this.l4 = awemePreloadHandler;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S1500000_34(HashMap map, HashMap<String, Bitmap> map2, String str, List<PlayPanelMatchParam> list, Context context, SessionInfo sessionInfo, Function1<? super SpannableStringBuilder, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = map;
        this.s0 = map2;
        this.l5 = str;
        this.l3 = list;
        this.l4 = context;
        this.l2 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S1500000_34(List list, List<String> list2, String str, Context context, FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI, BottomSheetDialog bottomSheetDialog, List<String> list3) {
        super(1);
        this.$t = list3;
        this.l4 = list;
        this.s0 = list2;
        this.l1 = str;
        this.l5 = context;
        this.l2 = fansGroupGuideAfterCreateCellUI;
        this.l3 = bottomSheetDialog;
    }
}
