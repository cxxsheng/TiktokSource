package com.ss.android.ugc.aweme.favorites.viewholder;

import X.C0XNL;
import X.C1693110u3G;
import X.C1698990uCk;
import X.C1HGI;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.exp.PlayletCoverSize43Experiment;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.util.EntertainmentLabelType;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectJumpPathExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public final class MediaPlayletViewHolder extends JediSimpleViewHolder<SeriesStructV2> {
    public int a;
    public final Lazy b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaPlayletViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3305, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MediaPlayletListViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 86));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(SeriesStructV2 seriesStructV2) throws Resources.NotFoundException {
        UrlModel urlModel;
        long j;
        long j2;
        long jLongValue;
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        DraweeView draweeView;
        final SeriesStructV2 item = seriesStructV2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (PlayletCoverSize43Experiment.LIZ() && (draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover)) != null) {
            ViewGroup.LayoutParams layoutParams = draweeView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) UIUtils.dip2Px(draweeView.getContext(), 48.0f);
            }
            float fDip2Px = UIUtils.dip2Px(draweeView.getContext(), 6.0f);
            RoundingParams roundingParams = ((GenericDraweeHierarchy) draweeView.getHierarchy()).getRoundingParams();
            if (roundingParams != null) {
                roundingParams.setCornersRadius(fDip2Px);
            }
            ((GenericDraweeHierarchy) draweeView.getHierarchy()).setRoundingParams(roundingParams);
        }
        FrescoHelper.LJIIJJI(item.coverUrl, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover));
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3xl_res_0x7f0ac215);
        final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tox);
        Lazy lazy = ProfileDarkBgExp.LIZ;
        ProfileDarkBgExp.LIZJ(this.itemView);
        if (item.enableUseNewEntData) {
            IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
            item.author.getUid();
            iMixPaymentTagServiceLIZIZ.LJFF(duxTextView2, item);
        } else {
            C1698990uCk.LIZIZ().LJ(duxTextView2, item.chargeInfo, item.author.getUid(), true);
        }
        if (item.preAccessData != null && !AccountProxyService.get().userService().isMe(item.author.getUid())) {
            C1693110u3G c1693110u3G = C1693110u3G.LIZIZ;
            EntertainmentItemLabel entertainmentItemLabel = new EntertainmentItemLabel();
            entertainmentItemLabel.type = EntertainmentLabelType.SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED.getValue();
            entertainmentItemLabel.text = this.itemView.getContext().getString(R.string.__res_0x7f111b90);
            c1693110u3G.LIZIZ(duxTextView2, entertainmentItemLabel, true);
        }
        if (TiktokSkinHelper.isNightMode()) {
            urlModel = item.darkIconUrl;
        } else {
            urlModel = item.lightIconUrl;
        }
        if (urlModel != null) {
            try {
                FrescoHelper.loadBitmapSynchronized(urlModel, duxTextView.getWidth(), duxTextView.getHeight(), new ConsumerC() { // from class: X.0Jd8
                    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                    public final void accept(Object obj) {
                        final Bitmap bitmap = (Bitmap) obj;
                        if (bitmap != null) {
                            final DuxTextView duxTextView3 = duxTextView;
                            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.05Ko
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    duxTextView3.setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(duxTextView3.getContext().getResources(), bitmap), (Drawable) null, (Drawable) null, (Drawable) null);
                                }
                            });
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediaPlayletViewHolder", "obi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        duxTextView.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f));
        duxTextView.setText(item.seriesName);
        Intrinsics.checkNotNull(textView);
        int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 0.0f);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        String str = null;
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.setMarginEnd(iDip2Px);
        }
        textView.setVisibility(4);
        textView.setText("");
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yzo);
        SeriesStatusStruct seriesStatusStruct = item.status;
        if (seriesStatusStruct != null) {
            str = seriesStatusStruct.statusDesc;
        }
        SeriesStatsStruct seriesStatsStruct = item.stats;
        if (seriesStatsStruct != null) {
            j = seriesStatsStruct.playVv;
            j2 = seriesStatsStruct.updatedToEpisode;
        } else {
            j = 0;
            j2 = 0;
        }
        Long l = item.watchedEpisode;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (this.a == 0 && SeriesCollectJumpPathExperiment.LIZ() && jLongValue != 0) {
            string = this.itemView.getResources().getString(R.string.__res_0x7f11578f, C1HGI.LIZ(j), String.valueOf(jLongValue), String.valueOf(j2));
            Intrinsics.checkNotNull(string);
        } else if (!TextUtils.isEmpty(str)) {
            string = this.itemView.getResources().getString(R.string.__res_0x7f11578a, C1HGI.LIZ(j), str);
            Intrinsics.checkNotNull(string);
        } else {
            string = this.itemView.getResources().getString(R.string.__res_0x7f115789, C1HGI.LIZ(j), String.valueOf(j2));
            Intrinsics.checkNotNull(string);
        }
        textView2.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaPlayletViewHolder.onBind.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                MediaPlayletViewHolder mediaPlayletViewHolder = MediaPlayletViewHolder.this;
                TextView textView3 = textView;
                Intrinsics.checkNotNull(textView3);
                int iDip2Px2 = (int) UIUtils.dip2Px(textView.getContext(), 0.0f);
                mediaPlayletViewHolder.getClass();
                ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
                String simpleName = null;
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.setMarginEnd(iDip2Px2);
                }
                textView.setVisibility(4);
                textView.setText("");
                MediaPlayletViewHolder mediaPlayletViewHolder2 = MediaPlayletViewHolder.this;
                mediaPlayletViewHolder2.withState((JediViewModel) mediaPlayletViewHolder2.b.getValue(), new ALambdaS506S0200000_33(MediaPlayletViewHolder.this, item, 18));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.vie.MediaPlayletViewHolder$onBind$4", "com_ss_android_ugc_aweme_favorites_viewholder_MediaPlayletViewHolder$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((MediaPlayletListViewModel) this.b.getValue()).Yk1(item);
    }
}
