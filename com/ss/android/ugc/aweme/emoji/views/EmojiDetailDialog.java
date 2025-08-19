package com.ss.android.ugc.aweme.emoji.views;

import X.C1734930v8i;
import X.C1739500vG5;
import X.C1739510vG6;
import X.C1739520vG7;
import X.C1739920vGl;
import X.C1740710vI2;
import X.C1742360vKh;
import X.C1883590z0U;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS49S0100000_12;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.experiment.HeyCanEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiDetailDialog extends EmojiBottomSheetDialog {
    public static final C1739520vG7 Companion = new Object() { // from class: X.0vG7
    };
    public final Lazy authorOrEmojiNameTv$delegate;
    public final Integer awemeType;
    public final Lazy cancelTv$delegate;
    public final String chatType;
    public final String displayName;
    public final Function0<Unit> doCollectObserver;
    public final Lazy emojiCollectTv$delegate;
    public final Lazy emojiIv$delegate;
    public final Lazy emojiViewAlbumDivider$delegate;
    public final Lazy emojiViewAlbumDivider2$delegate;
    public final Lazy emojiViewAlbumDivider3$delegate;
    public final Lazy emojiViewAlbumTv$delegate;
    public final Lazy emojiViewCreateCloneXTv$delegate;
    public final Lazy emojiViewSeeCloneXTv$delegate;
    public final long imageId;
    public final Long resourcesId;
    public final String singleHeyCanId;
    public final UrlModel urlModel;

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public int getLayouId() {
        return R.layout.__res_0x7f0d0f6a;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final DmtTextView getAuthorOrEmojiNameTv() {
        return (DmtTextView) this.authorOrEmojiNameTv$delegate.getValue();
    }

    private final DmtTextView getCancelTv() {
        return (DmtTextView) this.cancelTv$delegate.getValue();
    }

    private final DmtTextView getEmojiCollectTv() {
        return (DmtTextView) this.emojiCollectTv$delegate.getValue();
    }

    private final RemoteImageView getEmojiIv() {
        return (RemoteImageView) this.emojiIv$delegate.getValue();
    }

    private final View getEmojiViewAlbumDivider2() {
        return (View) this.emojiViewAlbumDivider2$delegate.getValue();
    }

    private final View getEmojiViewAlbumDivider3() {
        return (View) this.emojiViewAlbumDivider3$delegate.getValue();
    }

    private final DmtTextView getEmojiViewCreateCloneXTv() {
        return (DmtTextView) this.emojiViewCreateCloneXTv$delegate.getValue();
    }

    private final DmtTextView getEmojiViewSeeCloneXTv() {
        return (DmtTextView) this.emojiViewSeeCloneXTv$delegate.getValue();
    }

    public final View getEmojiViewAlbumDivider() {
        return (View) this.emojiViewAlbumDivider$delegate.getValue();
    }

    public final DmtTextView getEmojiViewAlbumTv() {
        return (DmtTextView) this.emojiViewAlbumTv$delegate.getValue();
    }

    private final void handleSerialEmoji() {
        StoreManager.LJ(CollectionsKt__CollectionsKt.mutableListOf(this.resourcesId).toString(), new ALambdaS904S0100000_20(this, 116));
    }

    private final void handleCloneXEmoji() {
        if (ImCloneXEmojiExperiment.LIZIZ && ImCloneXEmojiExperiment.LIZJ && ((Number) ImCloneXEmojiExperiment.LIZ.getValue()).intValue() > 0) {
            if (C1734930v8i.LIZ()) {
                getEmojiViewAlbumDivider3().setVisibility(0);
                getEmojiViewSeeCloneXTv().setVisibility(0);
                TouchAnimationUtils.alphaAnimation(getEmojiViewSeeCloneXTv());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEmojiViewSeeCloneXTv(), new ACListenerS49S0100000_12(this, 18));
                return;
            }
            getEmojiViewAlbumDivider2().setVisibility(0);
            getEmojiViewCreateCloneXTv().setVisibility(0);
            TouchAnimationUtils.alphaAnimation(getEmojiViewCreateCloneXTv());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEmojiViewCreateCloneXTv(), new ACListenerS49S0100000_12(this, 19));
        }
    }

    private final void handleSingleHeyCanEmoji() {
        List<C1739510vG6> listLIZIZ = C1742360vKh.LIZIZ(C1739510vG6[].class, C1739920vGl.LIZ().LIZ.getString("single_heycan_emoji_data", ""));
        if (!listLIZIZ.isEmpty()) {
            boolean z = true;
            for (C1739510vG6 c1739510vG6 : listLIZIZ) {
                if (Intrinsics.areEqual(c1739510vG6.LIZ, this.singleHeyCanId) && System.currentTimeMillis() - c1739510vG6.LIZJ < 86400000) {
                    if (IMExtensionsKt.isNonNullOrEmpty(c1739510vG6.LIZIZ)) {
                        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f112adc, c1739510vG6.LIZIZ);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (((C1739500vG5) HeyCanEmojiSetting.LIZIZ.getValue()).LIZIZ()) {
                            setAuthorOrEmojiDescTv(string);
                        }
                    }
                    z = false;
                }
            }
            if (!z) {
                return;
            }
        }
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.views.EmojiDetailDialog$handleSingleHeyCanEmoji$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.singleHeyCanId);
        sb.append(']');
        emojiApi.getSingleHeyCanAuthor(str, StringBuilderCache.release(sb)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 29), 19), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(316), 19));
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public void initView() {
        String string;
        TouchAnimationUtils.alphaAnimation(getEmojiCollectTv());
        TouchAnimationUtils.alphaAnimation(getCancelTv());
        LoadParams.Builder builder = new LoadParams.Builder(getEmojiIv());
        UrlModel urlModel = this.urlModel;
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZIZ = urlModel;
        loadParams.LJI = true;
        C1883590z0U.LIZIZ(builder.LIZ());
        Integer num = this.awemeType;
        if (num != null && num.intValue() == 510) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f112ad9);
        } else if (IMExtensionsKt.isNonNullOrEmpty(this.displayName)) {
            string = this.displayName;
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        Intrinsics.checkNotNull(string);
        setAuthorOrEmojiDescTv(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEmojiCollectTv(), new ACListenerS57S0100000_20(this, 86));
        Integer num2 = this.awemeType;
        if (num2 != null && num2.intValue() == 510 && IMExtensionsKt.isNonNullOrEmpty(this.singleHeyCanId)) {
            handleSingleHeyCanEmoji();
        } else {
            Integer num3 = this.awemeType;
            if (num3 != null && num3.intValue() == 511) {
                handleCloneXEmoji();
            } else {
                Long l = this.resourcesId;
                if (l != null && l.longValue() > 0) {
                    handleSerialEmoji();
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelTv(), new ACListenerS41S0100000_3(this, 324));
    }

    public final void setAuthorOrEmojiDescTv(String str) {
        if (!((C1739500vG5) HeyCanEmojiSetting.LIZIZ.getValue()).LIZIZ()) {
            getAuthorOrEmojiNameTv().setVisibility(8);
            return;
        }
        if (str.length() > 0) {
            if (getAuthorOrEmojiNameTv().getVisibility() == 0) {
                getAuthorOrEmojiNameTv().setText(str);
                return;
            }
            ViewGroup.LayoutParams layoutParams = getEmojiIv().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getEmojiIv(), marginLayoutParams);
            getAuthorOrEmojiNameTv().setVisibility(0);
            getAuthorOrEmojiNameTv().setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiDetailDialog(Context context, Integer num, String str, String str2, Long l, UrlModel urlModel, long j, String str3, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.awemeType = num;
        this.displayName = str;
        this.singleHeyCanId = str2;
        this.resourcesId = l;
        this.urlModel = urlModel;
        this.imageId = j;
        this.chatType = str3;
        this.doCollectObserver = function0;
        this.emojiIv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 136));
        this.authorOrEmojiNameTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 133));
        this.emojiCollectTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 135));
        this.emojiViewAlbumDivider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 137));
        this.emojiViewAlbumDivider2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 138));
        this.emojiViewAlbumDivider3$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 139));
        this.emojiViewAlbumTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 140));
        this.emojiViewCreateCloneXTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 141));
        this.emojiViewSeeCloneXTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 142));
        this.cancelTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 134));
    }
}
