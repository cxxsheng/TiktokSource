package com.bytedance.android.livesdk.widget;

import X.C04YG;
import X.C07NN;
import X.C0HJN;
import X.C1610470rty;
import X.C1637570sbg;
import X.C1746206lt;
import X.C1749006mL;
import X.C1749406mP;
import X.C1963307fo;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS5S0300000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS58S0201000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ScreenShotShareDialog extends LiveDialogFragment {
    public static final C1749406mP Companion = new Object() { // from class: X.06mP
    };
    public DataCenter dataCenter;
    public Disposable disposable;
    public View dividerLineView;
    public ViewGroup rootView;
    public TextView title;
    public final Integer colorMode = new SSettingKey<Integer>() { // from class: X.04Uh
    }.getValue();
    public final Boolean enableNewStyle = new SSettingKey<Boolean>() { // from class: X.06mO
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public final Boolean enableEnterAnim = new SSettingKey<Boolean>() { // from class: X.06mM
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public final Boolean enableItemPicSearch = new SSettingKey<Boolean>() { // from class: X.06mN
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public final Integer picSearchPosition = new SSettingKey<Integer>() { // from class: X.04VH
    }.getValue();
    public final Long firstEnterDelay = new SSettingKey<Long>() { // from class: X.04Ux
    }.getValue();
    public final Long itemEnterInterval = new SSettingKey<Long>() { // from class: X.04V4
    }.getValue();
    public final Long itemEnterDuration = new SSettingKey<Long>() { // from class: X.04V1
    }.getValue();
    public final List<LottieAnimationView> lottieViewList = new ArrayList();
    public String imageUrl = "";
    public final CompositeDisposable cd = new CompositeDisposable();

    public final void dismissSelf() {
        dismissAllowingStateLoss();
    }

    private final C1749006mL getItemView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4140, (ViewGroup) null);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wya);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wyb);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wyc);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wyd);
        Intrinsics.checkNotNull(viewInflate);
        return new C1749006mL(viewInflate, imageView, imageView2, lottieAnimationView, textView);
    }

    private final View initImChatView() {
        int i;
        C1749006mL itemView = getItemView();
        if (this.enableNewStyle.booleanValue()) {
            i = R.drawable.__res_0x7f086b93;
        } else {
            i = R.drawable.__res_0x7f086b92;
        }
        updateView(itemView, i, "私信好友");
        updateViewByColorMode(itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView.LIZ, new ACListenerS41S0100000_3(this, 235));
        return itemView.LIZ;
    }

    private final View initInformView() {
        Room room;
        User owner;
        int i;
        C1749006mL itemView = getItemView();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (owner = room.getOwner()) == null) {
            return null;
        }
        if (this.enableNewStyle.booleanValue()) {
            i = R.drawable.__res_0x7f086b9d;
        } else {
            i = R.drawable.__res_0x7f086b9c;
        }
        updateView(itemView, i, "举报");
        updateViewByColorMode(itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView.LIZ, new ACListenerS5S0300000_3(this, room, owner, 11));
        return itemView.LIZ;
    }

    private final View initWechatView() {
        int i;
        if (!C0HJN.LIZIZ(getContext(), "com.tencent.mm")) {
            return null;
        }
        C1749006mL itemView = getItemView();
        if (this.enableNewStyle.booleanValue()) {
            i = R.drawable.__res_0x7f086ba3;
        } else {
            i = R.drawable.__res_0x7f086ba1;
        }
        updateView(itemView, i, "分享微信");
        updateViewByColorMode(itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView.LIZ, new ACListenerS41S0100000_3(this, 236));
        return itemView.LIZ;
    }

    private final List<View> loadItemData() {
        ArrayList arrayList = new ArrayList();
        addView(arrayList, initImChatView(), -1);
        addView(arrayList, initWechatView(), -1);
        addView(arrayList, initInformView(), -1);
        View viewInitMultiSearchView = initMultiSearchView();
        Integer picSearchPosition = this.picSearchPosition;
        Intrinsics.checkNotNullExpressionValue(picSearchPosition, "picSearchPosition");
        addView(arrayList, viewInitMultiSearchView, picSearchPosition.intValue());
        return arrayList;
    }

    public final void openMultiSearchPage() {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.076l
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Bitmap> emmiter) {
                Intrinsics.checkNotNullParameter(emmiter, "emmiter");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.LIZ.imageUrl);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                    emmiter.onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bitmap is null, url=");
                sb.append(this.LIZ.imageUrl);
                emmiter.tryOnError(new NullPointerException(StringBuilderCache.release(sb)));
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleCreate.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 964), 626), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(550), 626)), this.cd);
    }

    public ScreenShotShareDialog() {
        setNoTitleAndCancelOutside(true);
    }

    private final void afterCreated() {
        this.disposable = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(this, 154), 626));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap<String, String> map = new HashMap<>();
        getCommonParams(map);
        iLiveLoggerLIZLLL.sendLog("livesdk_screenshot_pannel_show", map, Room.class, C274780Aj3.class);
    }

    private final void updatePanelByColorMode() {
        Integer num = this.colorMode;
        if (num != null && num.intValue() == 0) {
            ViewGroup viewGroup = this.rootView;
            if (viewGroup != null) {
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f087147);
            }
            TextView textView = this.title;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            }
            View view = this.dividerLineView;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1EFFFFFF"));
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            viewGroup2.setBackgroundResource(R.drawable.__res_0x7f087148);
        }
        TextView textView2 = this.title;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        View view2 = this.dividerLineView;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823"));
    }

    private final View initMultiSearchView() {
        RoomContext roomContextLIZLLL;
        String str;
        Map<String, String> map;
        Boolean bool;
        String str2 = null;
        if (!this.enableItemPicSearch.booleanValue() || (((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2)) != null && roomContextLIZLLL.isMediaRoom()) || C07NN.LIZLLL(this.dataCenter).Gg(PaidSceneEnum.ALL) || PadConfigUtils.LIZJ())) {
            return null;
        }
        C1749006mL itemView = getItemView();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            str = "搜同款";
        } else {
            str = "识别图片";
        }
        TextView textView = itemView.LJ;
        if (textView != null) {
            textView.setText(str);
        }
        updateViewByColorMode(itemView);
        Boolean bool2 = this.enableNewStyle;
        Boolean bool3 = this.enableEnterAnim;
        if (!bool2.booleanValue() && !bool3.booleanValue()) {
            ImageView imageView = itemView.LIZIZ;
            if (imageView != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF861E"));
                gradientDrawable.setShape(1);
                imageView.setBackground(gradientDrawable);
            }
            ImageView imageView2 = itemView.LIZJ;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.__res_0x7f086a90);
            }
            ImageView imageView3 = itemView.LIZJ;
            if (imageView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView3);
            }
            ImageView imageView4 = itemView.LIZJ;
            if (imageView4 != null) {
                showEnterAnimation(imageView4);
            }
        } else if (bool2.booleanValue() && !bool3.booleanValue()) {
            ImageView imageView5 = itemView.LIZIZ;
            if (imageView5 != null) {
                imageView5.setBackgroundResource(R.drawable.__res_0x7f086b97);
            }
            ImageView imageView6 = itemView.LIZJ;
            if (imageView6 != null) {
                imageView6.setBackgroundResource(R.drawable.__res_0x7f086a90);
            }
            ImageView imageView7 = itemView.LIZJ;
            if (imageView7 != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView7);
            }
            ImageView imageView8 = itemView.LIZJ;
            if (imageView8 != null) {
                showEnterAnimation(imageView8);
            }
        } else {
            ImageView imageView9 = itemView.LIZIZ;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(R.drawable.__res_0x7f086b97);
            }
            LottieAnimationView lottieAnimationView = itemView.LIZLLL;
            if (lottieAnimationView != null) {
                UtilityKotlinExtentionsKt.LJIL(lottieAnimationView);
            }
            LottieAnimationView lottieAnimationView2 = itemView.LIZLLL;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation("ttlive_shot_screen_pic_search_animation.json");
                this.lottieViewList.add(lottieAnimationView2);
            }
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null) {
            str2 = map.get("enter_from_merge");
        }
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", String.valueOf(str2)), TuplesKt.to("enter_method", "visual_live_screenshot_entrance"), TuplesKt.to("words_content", str));
        C2359291HGy.LIZLLL().sendLogNoPrefix("show_search_icon", mapMapOf, new Object[0]);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView.LIZ, new ACListenerS16S0200000_2(mapMapOf, this, 151));
        return itemView.LIZ;
    }

    public final HashMap<String, String> getCommonParams(HashMap<String, String> map) {
        map.put("request_page", "live_screenshot");
        return map;
    }

    public final ManyAnimator.Controller getMultiSearchAnimController(View view) {
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(view, 962);
        ManyAnimator.Companion.getClass();
        return C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ());
    }

    private final void showEnterAnimation(View view) {
        RxUtilKt.LIZIZ(Observable.just("").delay(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, view, 145), 626)), this.cd);
    }

    private final void updateViewByColorMode(C1749006mL c1749006mL) {
        if (c1749006mL == null) {
            return;
        }
        Integer num = this.colorMode;
        if (num != null && num.intValue() == 0) {
            TextView textView = c1749006mL.LJ;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                return;
            }
            return;
        }
        TextView textView2 = c1749006mL.LJ;
        if (textView2 == null) {
            return;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C1746206lt.LIZ.getValue().booleanValue()) {
            if (this.enableNewStyle.booleanValue()) {
                setStyle(1, R.style.__res_0x7f120c5b);
                return;
            } else {
                setStyle(1, R.style.__res_0x7f120c5a);
                return;
            }
        }
        setStyle(1, R.style.__res_0x7f120bb6);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.cd.clear();
        super.onDismiss(dialog);
        try {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commit();
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.scr16", "odis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALogger.e("ScreenShotShareDialog", e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.w.scr16", "odis", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ScreenShotShareDialog", e2);
        }
    }

    @JvmStatic
    public static final ScreenShotShareDialog getInstance(String url, DataCenter dataCenter) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        ScreenShotShareDialog screenShotShareDialog = new ScreenShotShareDialog();
        screenShotShareDialog.imageUrl = url;
        screenShotShareDialog.dataCenter = dataCenter;
        return screenShotShareDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wx9);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.dividerLineView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evc);
        File file = new File(this.imageUrl);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wx__res_0x7f0a95ed);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(Uri.fromFile(file).toString());
        }
        List<View> listLoadItemData = loadItemData();
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wx__res_0x7f0a95eb);
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            float screenWidth = ((ScreenUtils.getScreenWidth() - UIUtils.dip2Px(getContext(), 71.0f)) - (UIUtils.dip2Px(getContext(), 64.0f) * listLoadItemData.size())) / (listLoadItemData.size() + 1);
            int i = 0;
            for (Object obj : listLoadItemData) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                addView(linearLayout, (View) obj, (int) screenWidth, i);
                i = i2;
            }
            if (this.enableEnterAnim.booleanValue() && (!this.lottieViewList.isEmpty())) {
                long jLongValue = this.firstEnterDelay.longValue() + (this.itemEnterInterval.longValue() * (listLoadItemData.size() - 1));
                Long itemEnterDuration = this.itemEnterDuration;
                Intrinsics.checkNotNullExpressionValue(itemEnterDuration, "itemEnterDuration");
                RxUtilKt.LIZIZ(Observable.timer(jLongValue + itemEnterDuration.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 963), 626)), this.cd);
            }
        }
        updatePanelByColorMode();
        afterCreated();
    }

    private final void updateView(C1749006mL c1749006mL, int i, String str) {
        ImageView imageView = c1749006mL.LIZIZ;
        if (imageView != null) {
            imageView.setBackgroundResource(i);
        }
        TextView textView = c1749006mL.LJ;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private final void addView(List<View> list, View view, int i) {
        if (view == null) {
            return;
        }
        if (i > 0 && i <= list.size()) {
            list.add(i - 1, view);
        } else {
            list.add(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
        if (this.enableNewStyle.booleanValue()) {
            i = R.layout.__res_0x7f0d413f;
        } else {
            i = R.layout.__res_0x7f0d413e;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }

    private final void addView(LinearLayout linearLayout, View view, int i, int i2) {
        if (view == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 64.0f), -2);
        layoutParams.leftMargin = i;
        linearLayout.addView(view, layoutParams);
        if (this.enableEnterAnim.booleanValue()) {
            ALambdaS58S0201000_3 aLambdaS58S0201000_3 = new ALambdaS58S0201000_3(view, this, i2, 3);
            ManyAnimator.Companion.getClass();
            C1963307fo.LIZIZ(aLambdaS58S0201000_3, C1610470rty.LIZ()).LIZJ();
            view.setAlpha(0.0f);
            view.setTranslationY(UtilityKotlinExtentionsKt.LJIIJ(43));
            view.setScaleX(0.8f);
            view.setScaleY(0.8f);
        }
    }
}
