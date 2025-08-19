package com.minigame.merge.miniapp.feedback.msg;

import X.C0JEP;
import X.C476430IfW;
import android.content.SharedPreferences;
import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFeedbackRedDotRequester;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FeedBackRedDotTipsHelper extends ContextService<BdpAppContext> {
    public static final C0JEP Companion = new Object() { // from class: X.0JEP
    };
    public final Lazy a;
    public String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public WeakReference<View> feedbackUnreadDotViewWeak;
    public WeakReference<View> moreUnReadMsgDotViewWeak;

    public final String getFeedBackUnreadMsgStatus() {
        return (String) this.a.getValue();
    }

    public final SharedPreferences getUnReadMsgStatusSp() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-unReadMsgStatusSp>(...)");
        return (SharedPreferences) value;
    }

    public final String getUserId() {
        String str = this.b;
        if (str == null) {
            String str2 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
            this.b = str2;
            return str2;
        }
        return str;
    }

    public final void checkFeedBackRedDotStatus() {
        if (getUserId() == null) {
            return;
        }
        if (getUnReadMsgStatusSp().getBoolean("unread_msg_status_key", false)) {
            BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 386));
        } else {
            if (System.currentTimeMillis() - getUnReadMsgStatusSp().getLong("unread_msg_clear_time_key", 0L) < ((Number) this.c.getValue()).longValue() || System.currentTimeMillis() - getUnReadMsgStatusSp().getLong("newest_reply_status_false_key", 0L) < ((Number) this.d.getValue()).longValue()) {
                return;
            }
            getNewestReply();
        }
    }

    public final void feedbackItemRedDotViewClick() {
        View view;
        View view2;
        WeakReference<View> weakReference = this.moreUnReadMsgDotViewWeak;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setVisibility(8);
        }
        WeakReference<View> weakReference2 = this.feedbackUnreadDotViewWeak;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            view.setVisibility(8);
        }
        if (!getUnReadMsgStatusSp().getBoolean("unread_msg_status_key", false)) {
            return;
        }
        SharedPreferences.Editor editorEdit = getUnReadMsgStatusSp().edit();
        editorEdit.putLong("unread_msg_clear_time_key", System.currentTimeMillis());
        editorEdit.putBoolean("unread_msg_status_key", false);
        editorEdit.apply();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0IfW, com.bytedance.bdp.appbase.netapi.base.AbsNetRequester, com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFeedbackRedDotRequester] */
    public final void getNewestReply() {
        final BdpAppContext appContext = getAppContext();
        ?? r3 = new AbsFeedbackRedDotRequester(appContext) { // from class: X.0IfW
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        };
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycle(r3.appContext);
        chainCreate.runOnIO();
        Chain<N> map = chainCreate.map(AFLambdaS424S0000000_11.get$arr$(141));
        map.runOnIO();
        BdpTask.Builder builderBuildTask = r3.buildTask("newest_reply");
        if (builderBuildTask != null) {
            map.runOnTask(builderBuildTask);
        }
        Chain map2 = map.map(new ALambdaS948S0100000_11((C476430IfW) r3, 362));
        map2.runOnIO();
        Chain map3 = map2.map(new ALambdaS948S0100000_11(this, 363));
        map3.runOnMain();
        map3.map(new ALambdaS948S0100000_11(this, 364)).start();
    }

    public final void initFeedbackItemRedDotView(View view) {
        if (view == null) {
            return;
        }
        this.feedbackUnreadDotViewWeak = new WeakReference<>(view);
        BdpPool.getIOExecutor().execute(new Runnable() { // from class: X.0JEN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.checkFeedBackRedDotStatus();
            }
        });
    }

    public final void initMoreMenuRedDotView(View msgTipsView) {
        Intrinsics.checkNotNullParameter(msgTipsView, "msgTipsView");
        this.moreUnReadMsgDotViewWeak = new WeakReference<>(msgTipsView);
        BdpPool.getIOExecutor().execute(new Runnable() { // from class: X.0JEO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.checkFeedBackRedDotStatus();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBackRedDotTipsHelper(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 385));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(330));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(329));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(appContext, this, 79));
    }
}
