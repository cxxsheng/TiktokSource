package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1529180pmr;
import X.C1532930psu;
import X.C1532960psx;
import X.C1AXP;
import X.C23435090c;
import android.content.DialogInterface;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes26.dex */
public class ALambdaS191S1200000_31 extends Lambda implements Function2 {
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
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS191S1200000_31 aLambdaS191S1200000_31, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        EventMapBuilder eventMapBuilderLJ = ((SearchWebGlobalConfigService.AnonymousClass1) aLambdaS191S1200000_31.l2).LJ((WebView) aLambdaS191S1200000_31.l1, aLambdaS191S1200000_31.s0);
        eventMapBuilderLJ.appendParam("click_position", "no_jump");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_h5_jump_pop_click", eventMapBuilderLJ.builder(), "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService", "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService$createWebViewClientDelegate$1$shouldOverrideUrlLoading$1$5$2", "invoke", "(Landroid/content/DialogInterface;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS191S1200000_31 aLambdaS191S1200000_31, Object obj, Object obj2) {
        String conversationId;
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (FragmentActivity) aLambdaS191S1200000_31.l1, C23435090c.LIZJ(iIntValue), null, null, 0, false, null, false, 252, null);
        C0MRZ.LIZIZ("TransferPaymentUtils", errorMsg);
        Conversation conversation = (Conversation) aLambdaS191S1200000_31.l2;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        C1AXP.LIZLLL(conversationId, aLambdaS191S1200000_31.s0, errorMsg, false);
        return new Pair(Boolean.FALSE, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS191S1200000_31 aLambdaS191S1200000_31, Object obj, Object obj2) {
        String sessionId;
        BulletCardView bulletCardView;
        BulletCardView bulletCardView2;
        CacheItemStatus status = (CacheItemStatus) obj;
        CacheItem cacheItem = (CacheItem) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(cacheItem, "cacheItem");
        int i = C1529180pmr.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    IPreRenderCallback.DefaultImpls.onFailed$default((IPreRenderCallback) aLambdaS191S1200000_31.l1, PoolResult.FAIL_LOAD_ERROR, null, 2, null);
                    if (((C1532930psu) aLambdaS191S1200000_31.l2).LIZIZ.LIZ(aLambdaS191S1200000_31.s0)) {
                        C1532930psu c1532930psu = (C1532930psu) aLambdaS191S1200000_31.l2;
                        View view = cacheItem.getView();
                        c1532930psu.getClass();
                        if (view != null && (view instanceof BulletContainerView) && (bulletCardView2 = (BulletCardView) view) != null) {
                            bulletCardView2.release();
                        }
                        ((C1532930psu) aLambdaS191S1200000_31.l2).LIZIZ.LIZJ(aLambdaS191S1200000_31.s0);
                    }
                }
            } else {
                View view2 = cacheItem.getView();
                if (!(view2 instanceof BulletCardView) || (bulletCardView = (BulletCardView) view2) == null || (sessionId = bulletCardView.getSessionId()) == null) {
                    sessionId = "";
                }
                ((IPreRenderCallback) aLambdaS191S1200000_31.l1).onSuccess(sessionId);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreRender cacheKey ");
                sb.append(aLambdaS191S1200000_31.s0);
                sb.append(" success");
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
            }
        } else {
            C1532960psx c1532960psx = ((C1532930psu) aLambdaS191S1200000_31.l2).LIZIZ;
            String uniqueSchema = aLambdaS191S1200000_31.s0;
            c1532960psx.getClass();
            Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
            c1532960psx.LIZIZ.put(uniqueSchema, cacheItem);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1200000_31(SearchWebGlobalConfigService.AnonymousClass1 anonymousClass1, WebView webView, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = anonymousClass1;
        this.l1 = webView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1200000_31(FragmentActivity fragmentActivity, Conversation conversation, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = conversation;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1200000_31(C1532930psu c1532930psu, String str, IPreRenderCallback iPreRenderCallback, int i) {
        super(2);
        this.$t = i;
        this.l2 = c1532930psu;
        this.s0 = str;
        this.l1 = iPreRenderCallback;
    }
}
