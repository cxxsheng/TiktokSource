package com.ss.android.ugc.aweme.im.business.chat.feature.playpanel;

import X.C1712310uYE;
import X.C1729830v0U;
import X.C1754620veT;
import X.C555440Ljf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelItemBadge;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.PlayPanelMatchParam;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InputFeaturePanelItemAdapter extends RecyclerView.Adapter<FeaturePanelViewHolder> {
    public final SessionInfo a;
    public final Function0<Unit> b;
    public final List<C1729830v0U> c;
    public final Set<String> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public InputFeaturePanelItemAdapter(SessionInfo sessionInfo, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.a = sessionInfo;
        this.b = dismissAction;
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18db, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new FeaturePanelViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* loaded from: classes24.dex */
    public final class FeaturePanelViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final /* synthetic */ InputFeaturePanelItemAdapter e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeaturePanelViewHolder(InputFeaturePanelItemAdapter inputFeaturePanelItemAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.e = inputFeaturePanelItemAdapter;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 373));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 374));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 372));
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 498));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String kind;
        String str2;
        String conversationId;
        FeaturePanelViewHolder holder = (FeaturePanelViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C1729830v0U item = (C1729830v0U) ((ArrayList) this.c).get(i);
        final int i2 = i + 1;
        final Function0<Unit> dismissAction = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        FeaturePanelDataManager featurePanelDataManager = FeaturePanelDataManager.LIZ;
        String str3 = item.LJ;
        List<PlayPanelMatchParam> list = item.LJFF;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FeaturePanelDataManager.LIZJ(str3, list, context, holder.e.a, new ALambdaS913S0100000_29(holder, 357));
        String str4 = item.LJI;
        List<PlayPanelMatchParam> list2 = item.LJII;
        Context context2 = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FeaturePanelDataManager.LIZJ(str4, list2, context2, holder.e.a, new ALambdaS913S0100000_29(holder, 358));
        if (item.LJIIJJI) {
            ImageView imageView = (ImageView) holder.d.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = (ImageView) holder.d.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        if (item.LJIILIIL) {
            if (!holder.e.d.contains(item.LIZIZ)) {
                holder.e.d.add(item.LIZIZ);
                SessionInfo sessionInfo = holder.e.a;
                if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                    str2 = "chat_half";
                } else {
                    str2 = "chat";
                }
                SessionInfo sessionInfo2 = holder.e.a;
                if (sessionInfo2 != null && (conversationId = sessionInfo2.getConversationId()) != null) {
                    C1712310uYE c1712310uYE = new C1712310uYE("im_input_game_module_btn_show", conversationId, str2);
                    c1712310uYE.LIZJ("button_index", String.valueOf(i2));
                    c1712310uYE.LIZJ("button_name", item.LJ);
                    c1712310uYE.LIZJ("button_type", item.LIZIZ);
                    c1712310uYE.LIZJ("subtitle", item.LJI);
                    c1712310uYE.report();
                }
            }
            if (item.LJIIJJI && holder.e.a != null && item.LIZIZ.length() > 0) {
                FeaturePanelItemBadge featurePanelItemBadge = item.LJIIL;
                if (featurePanelItemBadge != null) {
                    kind = featurePanelItemBadge.getKind();
                } else {
                    kind = null;
                }
                if (Intrinsics.areEqual(kind, "conversation")) {
                    C1754620veT.LIZ(holder.e.a.getConversationId()).LJIJI(item.LIZIZ, ProfileManager.VERSION);
                }
            }
        }
        if (!TiktokSkinHelper.isNightMode() || (str = item.LIZLLL) == null) {
            str = item.LIZJ;
        }
        FrescoLoadParams frescoLoadParams = new C555440Ljf((ImageView) holder.a.getValue()).LIZ;
        frescoLoadParams.LIZLLL = str;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        View view = holder.itemView;
        final InputFeaturePanelItemAdapter inputFeaturePanelItemAdapter = holder.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0v0S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1729810v0S.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1729810v0S viewOnClickListenerC1729810v0S, View view2) {
                String str5;
                String simpleName;
                String conversationId2;
                viewOnClickListenerC1729810v0S.getClass();
                Fragment fragmentLIZ = C1728220uxt.LIZ(22, view2);
                AbstractC1722200uoB abstractC1722200uoB = item.LJIIIZ;
                if (abstractC1722200uoB != null) {
                    Context context3 = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    abstractC1722200uoB.LJII(context3, fragmentLIZ);
                }
                SessionInfo sessionInfo3 = inputFeaturePanelItemAdapter.a;
                if (sessionInfo3 != null && sessionInfo3.getFromHalfScreen()) {
                    str5 = "chat_half";
                } else {
                    str5 = "chat";
                }
                SessionInfo sessionInfo4 = inputFeaturePanelItemAdapter.a;
                if (sessionInfo4 != null && (conversationId2 = sessionInfo4.getConversationId()) != null) {
                    C1729830v0U c1729830v0U = item;
                    int i3 = i2;
                    C1712310uYE c1712310uYE2 = new C1712310uYE("im_input_game_module_btn_click", conversationId2, str5);
                    c1712310uYE2.LIZJ("button_name", c1729830v0U.LJ);
                    c1712310uYE2.LIZJ("button_index", String.valueOf(i3));
                    c1712310uYE2.LIZJ("button_type", c1729830v0U.LIZIZ);
                    c1712310uYE2.LIZJ("subtitle", c1729830v0U.LJI);
                    c1712310uYE2.report();
                }
                dismissAction.invoke();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1729810v0S.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.playpanel.InputFeaturePanelItemAdapter$FeaturePanelViewHolder$bind$4", "com_ss_android_ugc_aweme_im_business_chat_feature_playpanel_InputFeaturePanelItemAdapter$FeaturePanelViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
