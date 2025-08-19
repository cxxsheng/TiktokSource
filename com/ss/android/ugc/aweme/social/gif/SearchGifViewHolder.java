package com.ss.android.ugc.aweme.social.gif;

import X.C0DWI;
import X.C0DWR;
import X.C0DWS;
import X.C0DZ9;
import X.C0XNL;
import X.C2263811DcO;
import X.InterfaceC1744070vNS;
import X.InterfaceC1893780zGv;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes44.dex */
public final class SearchGifViewHolder extends C0DZ9<SearchGifViewHolder, GifEmoji> implements InterfaceC1744070vNS {
    public final InterfaceC1893780zGv b;
    public GifScene c;
    public final CommentColorMode d;
    public final Lazy e;
    public final RemoteImageView f;
    public boolean g;
    public C2263811DcO h;

    @Override // X.InterfaceC1744070vNS
    public final void R1() {
    }

    @Override // X.InterfaceC1744070vNS
    public final void onFail() {
    }

    @Override // X.C0DZ9, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1744070vNS
    public final void onSuccess() {
        this.g = true;
    }

    public final Emoji h2() {
        long jLongValue;
        int iIntValue;
        Integer height;
        Integer width;
        Emoji emoji = new Emoji();
        UrlModel origin = ((GifEmoji) getItem()).getOrigin();
        if (origin == null) {
            origin = new UrlModel();
        }
        emoji.setAnimateUrl(origin);
        UrlModel thumbnail = ((GifEmoji) getItem()).getThumbnail();
        if (thumbnail == null) {
            thumbnail = new UrlModel();
        }
        emoji.setStaticUrl(thumbnail);
        Long imageId = ((GifEmoji) getItem()).getImageId();
        if (imageId != null) {
            jLongValue = imageId.longValue();
        } else {
            jLongValue = 0;
        }
        emoji.setId(jLongValue);
        UrlModel origin2 = ((GifEmoji) getItem()).getOrigin();
        int iIntValue2 = 0;
        if (origin2 != null && (width = origin2.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        emoji.setWidth(iIntValue);
        UrlModel origin3 = ((GifEmoji) getItem()).getOrigin();
        if (origin3 != null && (height = origin3.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        emoji.setHeight(iIntValue2);
        emoji.setStickerType(((GifEmoji) getItem()).getStickerType());
        emoji.setAnimateType(((GifEmoji) getItem()).getAnimateType());
        emoji.setDisplayName(this.itemView.getContext().getString(R.string.__res_0x7f112aaa));
        emoji.setLogPb(((GifEmoji) getItem()).getLogPb());
        return emoji;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onCreate() {
        super.onCreate();
        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 521);
        C0DWI proxy = getProxy();
        if (proxy != null) {
            C0DWS c0dwsLIZ = C0DWR.LIZ(this.a, proxy.getStore());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SearchGifViewHolder.class.getName());
            sb.append('_');
            sb.append(GifEmojiViewModel.class.getName());
            JediViewModel jediViewModel = (JediViewModel) c0dwsLIZ.LIZ(StringBuilderCache.release(sb), GifEmojiViewModel.class);
            MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(GifEmojiViewModel.class);
            if (middlewareBindingCreate != null) {
                middlewareBindingCreate.binding(jediViewModel);
            }
            jediViewModel.initialize(aLambdaS921S0100000_37);
            ISubscriber.DefaultImpls.subscribe$default(this, jediViewModel, null, AFLambdaS450S0000000_37.get$arr$(104), 1, null);
            GenericDraweeHierarchy hierarchy = this.f.getHierarchy();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hierarchy.setPlaceholderImage(new ColorDrawable(CommentColorUtil.LIZ(context, R.color.__res_0x7f06001d, this.d)));
            GenericDraweeHierarchy hierarchy2 = this.f.getHierarchy();
            RoundingParams roundingParams = this.f.getHierarchy().getRoundingParams();
            if (roundingParams != null) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                roundingParams.setOverlayColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060004, this.d));
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                roundingParams.setBorderColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f0600f3, this.d));
            } else {
                roundingParams = null;
            }
            hierarchy2.setRoundingParams(roundingParams);
            return;
        }
        throw new IllegalStateException("proxy not bound to viewHolder yet");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchGifViewHolder(ViewGroup parent, InterfaceC1893780zGv gifEmojiActionListener, GifScene scene, CommentColorMode colorMode) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(gifEmojiActionListener, "gifEmojiActionListener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d045f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b = gifEmojiActionListener;
        this.c = scene;
        this.d = colorMode;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, Reflection.getOrCreateKotlinClass(GifEmojiListViewModel.class), this, 91));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.image);
        remoteImageView.setDrawingCacheEnabled(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder$mImage$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, SearchGifViewHolder$mImage$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(SearchGifViewHolder$mImage$1$1 searchGifViewHolder$mImage$1$1, View view) {
                String simpleName;
                SearchGifViewHolder searchGifViewHolder = searchGifViewHolder$mImage$1$1.a;
                if (searchGifViewHolder.g) {
                    InterfaceC1893780zGv interfaceC1893780zGv = searchGifViewHolder.b;
                    Intrinsics.checkNotNull(view);
                    interfaceC1893780zGv.LIZIZ(view, searchGifViewHolder$mImage$1$1.a.h2(), searchGifViewHolder$mImage$1$1.a.getAdapterPosition(), searchGifViewHolder$mImage$1$1.a.c);
                }
                SearchGifViewHolder searchGifViewHolder2 = searchGifViewHolder$mImage$1$1.a;
                searchGifViewHolder2.withState((JediViewModel) searchGifViewHolder2.e.getValue(), new ALambdaS921S0100000_37(searchGifViewHolder$mImage$1$1.a, 520));
                SearchGifViewHolder searchGifViewHolder3 = searchGifViewHolder$mImage$1$1.a;
                searchGifViewHolder3.getClass();
                if (CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
                    searchGifViewHolder3.withState((JediViewModel) searchGifViewHolder3.e.getValue(), new ALambdaS172S1100000_48("comment_general_emoji_click", searchGifViewHolder3, 21));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(searchGifViewHolder$mImage$1$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.gif3.SearchGifViewHolder$mImage$1$1", "com_ss_android_ugc_aweme_social_gif_SearchGifViewHolder$mImage$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.f = remoteImageView;
    }
}
