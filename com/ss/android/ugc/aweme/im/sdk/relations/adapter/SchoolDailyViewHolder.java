package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.C0XNL;
import X.C1373505Ja;
import X.C1736950vBy;
import X.C1849320y7D;
import X.C1849950y8E;
import X.C1850040y8N;
import X.C1850720y9T;
import X.C1850730y9U;
import X.C1850840y9f;
import X.C1866710yZG;
import X.C579310Mh4;
import X.C817760Vvn;
import X.InterfaceC1848900y6X;
import X.InterfaceC1849940y8D;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SchoolInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class SchoolDailyViewHolder extends C1850730y9U {
    public static final /* synthetic */ int p = 0;
    public final TextView e;
    public final AvatarImageView f;
    public final ImageView g;
    public final TextView h;
    public final View i;
    public final View j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final RemoteImageView f10800m;
    public C1849950y8E<?> n;
    public SchoolInfo o;

    @Override // X.C1850730y9U
    public final void bind() {
        h2(null);
    }

    public final void i2() {
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.k;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSchoolDailyReadEvent(C1850720y9T event) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        SchoolInfo schoolInfo = this.o;
        if (schoolInfo != null && (strLIZ = schoolInfo.LIZ()) != null && Intrinsics.areEqual(strLIZ, event.LIZ)) {
            i2();
            SchoolInfo schoolInfo2 = this.o;
            if (schoolInfo2 != null) {
                schoolInfo2.LIZLLL();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDailyViewHolder(View itemView) {
        String text;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.f = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4l4_res_0x7f0ac68f);
        this.g = imageView;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ly_res_0x7f0ab3a0);
        this.h = textView;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l90);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4mh_res_0x7f0ac6a0);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4tn_res_0x7f0ac7c1);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ojm);
        this.f10800m = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnj);
        imageView.setVisibility(8);
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.im_bg_session_school);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.BGPrimary));
            Context context = itemView.getContext();
            textView.setText((context == null || (text = context.getText(R.string.__res_0x7f1145cc)) == null) ? "" : text);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bg_im_online_list_cell_ring_hint));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bg_im_online_list_cell_dot_hint));
        }
        imageView.setImageResource(R.drawable.im_bg_im_online_list_cell_red_dot_large);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0y9R
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }
        });
        imageView.setImageDrawable(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bottom_tab_dot));
    }

    public final void h2(final SchoolInfo schoolInfo) {
        String strLIZIZ;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolDailyViewHolder bind, url is ");
        C1849950y8E<?> c1849950y8E = null;
        if (schoolInfo != null) {
            strLIZIZ = schoolInfo.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.o = schoolInfo;
        if (this.itemView.getContext() != null && schoolInfo != null) {
            String strLIZIZ2 = schoolInfo.LIZIZ();
            if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.f);
                Lazy<Drawable> lazy = TopRecommendOnlineUserListAdapter.k;
                frescoLoadParams.LJJIIJ = lazy.getValue();
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(true);
                builderNewBuilder.LIZIZ = UIUtils.dip2Px(this.itemView.getContext(), 0.5f);
                builderNewBuilder.LIZJ = C817760Vvn.LIZIZ(R.color.__res_0x7f060f2f);
                frescoLoadParams.LJJ = builderNewBuilder.build();
                frescoLoadParams.setCallerId("cause_SchoolDailyViewHolder");
                frescoLoadParams.LJJIIZ = lazy.getValue();
                frescoLoadParams.LIZLLL = schoolInfo.LIZIZ();
                ImFrescoHelper.loadFresco(frescoLoadParams);
            } else {
                AvatarImageView avatarImageView = this.f;
                if (avatarImageView != null) {
                    avatarImageView.setImageDrawable(TopRecommendOnlineUserListAdapter.k.getValue());
                }
            }
            final String strLIZ = schoolInfo.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            ImageView imageView = this.a;
            if (imageView != null) {
                imageView.setPadding(0, 0, 0, 0);
            }
            TextView textView = this.e;
            if (textView != null) {
                textView.setText(PlatformAbility.LIZIZ.getBrand().getString(R.string.__res_0x7f1148d6, (Map<String, String>) null));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.adapter.SchoolDailyViewHolder.bind.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    anonymousClass2.getClass();
                    if (!C1373505Ja.LIZIZ(view, 500L)) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        InterfaceC1848900y6X school = platformAbility.getSchool();
                        Context context = SchoolDailyViewHolder.this.itemView.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        school.LJ((Activity) context, strLIZ, new ALambdaS903S0100000_19(view, BuildConfig.VERSION_CODE));
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJJIFFI("to_user_id", platformAbility.getAccount().getCurUserId());
                        c1849320y7D.LJIL(schoolInfo.LIZJ() ? 1 : 0, "has_update_circle");
                        c1849320y7D.LJJIFFI("type", "school_daily");
                        c1849320y7D.LJJIFFI("awe_type", "business");
                        c1849320y7D.LJJIFFI("click_type", "cell");
                        c1849320y7D.LJIL(SchoolDailyViewHolder.this.getAdapterPosition() + 1, "index");
                        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                        Context context2 = SchoolDailyViewHolder.this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ContextExtKt.LIZ(context2);
                        c1736950vByLIZJ.getClass();
                        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
                        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass2.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.ada.SchoolDailyViewHolder$bind$2", "com_ss_android_ugc_aweme_im_sdk_relations_adapter_SchoolDailyViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (schoolInfo.LIZJ()) {
                i2();
                View view = this.k;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                i2();
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("to_user_id", PlatformAbility.LIZIZ.getAccount().getCurUserId());
            c1849320y7D.LJIL(schoolInfo.LIZJ() ? 1 : 0, "has_update_circle");
            c1849320y7D.LJJIFFI("type", "business");
            c1849320y7D.LJJIFFI("awe_type", "school_daily");
            c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ContextExtKt.LIZ(context);
            c1736950vByLIZJ.getClass();
            c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
            C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
            C1849950y8E<?> c1849950y8ELIZ = C1850040y8N.LIZ(new SchoolDailyShoot(schoolInfo), null, this.n);
            if (c1849950y8ELIZ != null) {
                c1849950y8ELIZ.LIZ(new InterfaceC1849940y8D() { // from class: X.0y9Q
                    @Override // X.InterfaceC1849940y8D
                    public final AppCompatTextView LIZIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final View LIZLLL() {
                        return null;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final String getAweType() {
                        return "recommend";
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final RemoteImageView LIZJ() {
                        return this.LIZ.f10800m;
                    }

                    @Override // X.InterfaceC1849940y8D
                    public final List<View> LJFF() {
                        return CollectionsKt__CollectionsJVMKt.listOf(this.LIZ.g);
                    }
                });
                c1849950y8E = c1849950y8ELIZ;
            }
            this.n = c1849950y8E;
        }
    }
}
