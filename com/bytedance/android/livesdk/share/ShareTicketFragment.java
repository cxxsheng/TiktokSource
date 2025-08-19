package com.bytedance.android.livesdk.share;

import X.C04YA;
import X.C04YI;
import X.C0WW3;
import X.C0XNL;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1713006gX;
import X.C21244117y8;
import X.C285730B1s;
import X.C929640aBr;
import X.InterfaceC1774330wAG;
import X.InterfaceC918970Zue;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACallableS393S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes52.dex */
public final class ShareTicketFragment extends C04YA {
    public HSImageView A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f6907J;
    public User K;
    public long M;
    public ImageModel N;

    /* renamed from: O, reason: collision with root package name */
    public Map<String, String> f6908O;
    public boolean P;
    public ViewGroup c;
    public View d;
    public HSImageView e;
    public TextView f;
    public ImageView g;
    public TextView h;
    public ImageView j;
    public TextView k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f6909m;
    public TextView n;
    public TextView o;
    public LinearLayout p;
    public ImageView q;
    public HSImageView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f6910t;
    public ConstraintLayout u;
    public ConstraintLayout v;
    public ConstraintLayout w;
    public ConstraintLayout x;
    public HSImageView y;
    public ConstraintLayout z;
    public final CompositeDisposable F = new CompositeDisposable();
    public String L = "";
    public String Q = "4";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/share/ShareTicketFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShareTicketFragment";
    }

    public final String wV() {
        int i = this.f6907J;
        if (i != 3) {
            if (i != 4) {
                String str = this.Q;
                if (Intrinsics.areEqual(str, "4") || !Intrinsics.areEqual(str, "5")) {
                }
            }
            return "boost_ticket";
        }
        return "friend_ticket";
    }

    public final String xV() {
        int i = this.f6907J;
        if (i != 3) {
            if (i != 4) {
                return this.Q;
            }
            return "5";
        }
        return "4";
    }

    public final String getEnterFromMerge() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null) {
            string = arguments.getString("source");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "share_alert")) {
            return "share_alert";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("source");
        } else {
            string2 = null;
        }
        if (Intrinsics.areEqual(string2, "ticket_panel")) {
            return "ticket_panel";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("source");
        }
        Intrinsics.areEqual(string3, "chat");
        return "chat";
    }

    public final void zV() {
        String string;
        HashMap map = new HashMap(2);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("secUid")) == null) {
            string = "";
        }
        map.put("sec_user_id", string);
        C1713006gX.LIZLLL().LIZ().showUserProfile("0", null, map);
    }

    public final void AV() {
        Map mutableMap;
        String string;
        String string2;
        C1713006gX.LIZLLL().getClass();
        LivePosterApiService livePosterApiService = (LivePosterApiService) LiveClient.get().getService(LivePosterApiService.class);
        if (livePosterApiService == null) {
            return;
        }
        HV(true);
        Map<String, String> map = this.f6908O;
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.put("button_type", "get_ticket");
        } else {
            mutableMap = null;
        }
        C285730B1s.LIZ("livesdk_paidlive_get_friend_ticket_page_button_click", mutableMap);
        HashMap<String, String> map2 = new HashMap<>();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("ticketId")) == null) {
            string = "";
        }
        map2.put("id", string);
        map2.put("id_type", ProfileManager.VERSION);
        map2.put("grab_type", xV());
        map2.put("from_user_id", "0");
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("secUid")) != null) {
            str = string2;
        }
        map2.put("from_user_sec_id", str);
        ((InterfaceC918970Zue) livePosterApiService.grabPaidLiveTicket(map2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 644), 410), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 645), 410));
    }

    public final String vV() {
        String string;
        String string2;
        String string3;
        String str;
        StringBuilder sb = new StringBuilder("sslocal://webcast_redirect?entry=paid_live_ticket&need_login=true");
        Bundle arguments = getArguments();
        String string4 = null;
        if (arguments != null) {
            string = arguments.getString("secUid");
        } else {
            string = null;
        }
        String strWV = wV();
        Bundle arguments2 = getArguments();
        String str2 = "";
        if (arguments2 == null || (string2 = arguments2.getString("roomId")) == null) {
            string2 = "";
        }
        if (string2.length() <= 0) {
            string2 = "0";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&ticket_id=");
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("ticketId")) == null) {
            string3 = "";
        }
        sb2.append(string3);
        sb2.append("&room_id=");
        sb2.append(string2);
        sb2.append("&share_from_user_id=");
        sb2.append(string);
        sb2.append("&share_from_type=");
        sb2.append(strWV);
        sb2.append("&enter_from_merge=");
        sb2.append(getEnterFromMerge());
        sb2.append("&enter_method=");
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string4 = arguments4.getString("source");
        }
        if (Intrinsics.areEqual(string4, "share_alert")) {
            str2 = "token";
        }
        sb2.append(str2);
        sb2.append("&ticket_entrance=");
        if (this.P) {
            str = "get_friend_ticket_suc_page";
        } else {
            str = "get_friend_ticket_page";
        }
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        String string5 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        return string5;
    }

    public final void BV() {
        String string;
        String string2;
        String str;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        Object objFirstOrNull;
        List<String> list;
        String str2;
        List<String> list2;
        int i = this.G + 1;
        this.G = i;
        if (i < 2) {
            return;
        }
        this.G = 0;
        HV(false);
        if (this.I && this.H) {
            ConstraintLayout constraintLayout = this.w;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
        } else {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_USER_INFO_PULL_ERROR, null, null, null, null, 30, null);
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11af47));
        }
        Pair[] pairArr = new Pair[10];
        Bundle arguments = getArguments();
        String str3 = "";
        if (arguments == null || (string = arguments.getString("secUid")) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("share_from_user_id", string);
        pairArr[1] = TuplesKt.to("ticket_sku_id", xV());
        pairArr[2] = TuplesKt.to("enter_from_merge", getEnterFromMerge());
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("source");
        } else {
            string2 = null;
        }
        if (!Intrinsics.areEqual(string2, "share_alert")) {
            str = "";
        } else {
            str = "token";
        }
        pairArr[3] = TuplesKt.to("enter_method", str);
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("ticketStatus")) == null) {
            string3 = "sale";
        }
        pairArr[4] = TuplesKt.to("ticket_status", string3);
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("ticketId")) == null) {
            string4 = "";
        }
        pairArr[5] = TuplesKt.to("ticket_id", string4);
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string5 = arguments5.getString("ticketType")) == null) {
            string5 = "";
        }
        pairArr[6] = TuplesKt.to("ticket_type", string5);
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (string6 = arguments6.getString("roomStatus")) == null) {
            string6 = "";
        }
        pairArr[7] = TuplesKt.to("paid_liveshow_room_status", string6);
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (string7 = arguments7.getString("roomId")) == null) {
            string7 = "";
        }
        pairArr[8] = TuplesKt.to("paid_liveshow_room_id", string7);
        pairArr[9] = TuplesKt.to("share_from_type", wV());
        this.f6908O = MapsKt__MapsKt.mapOf(pairArr);
        User user = this.K;
        if (user != null) {
            TextView textView = this.h;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(user.getNickName());
                textView.setText(StringBuilderCache.release(sb));
            }
            HSImageView hSImageView = this.e;
            ImageModel imageModel = new ImageModel();
            ArrayList arrayList = new ArrayList();
            ImageModel avatarMedium = user.getAvatarMedium();
            if (avatarMedium == null || (list2 = avatarMedium.mUrls) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) == null) {
                objFirstOrNull = "";
            }
            arrayList.add(objFirstOrNull);
            imageModel.mUrls = arrayList;
            ImageModel avatarMedium2 = user.getAvatarMedium();
            if (avatarMedium2 != null && (list = avatarMedium2.mUrls) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                str3 = str2;
            }
            imageModel.setUri(str3);
            ImageLoader.LJII(hSImageView, imageModel, -1, -1, new ImageLoadListenerAdapter() { // from class: X.0BU6
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
                    this.LIZ.E = true;
                }
            });
            ImageLoader.LJII(this.l, this.N, C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070ce4), C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070ce8), new ImageLoadListenerAdapter() { // from class: X.0BU7
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
                    this.LIZ.D = true;
                }
            });
            ImageLoader.LIZIZ(this.r, R.drawable.__res_0x7f086492);
            ImageLoader.LIZIZ(this.A, R.drawable.__res_0x7f086561);
            TextView textView2 = this.f6909m;
            if (textView2 != null) {
                textView2.setText(this.L);
            }
            TextView textView3 = this.n;
            if (textView3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                String str4 = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA).format(new Date(this.M * 1000));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                sb2.append(str4);
                sb2.append(" 直播");
                textView3.setText(StringBuilderCache.release(sb2));
            }
            TextView textView4 = this.k;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11958f));
            }
            TextView textView5 = this.f;
            if (textView5 != null) {
                textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b08b));
            }
            TextView textView6 = this.o;
            if (textView6 != null) {
                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b08a));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(this, 830));
            }
            ImageView imageView = this.g;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 831));
            }
            Context context = getContext();
            if (context != null) {
                LinearLayout linearLayout = this.p;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS19S0200000_6(this, context, 49));
                }
                ConstraintLayout constraintLayout2 = this.z;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
            }
        }
        int i2 = this.f6907J;
        if (i2 != 4 && i2 != 3) {
            C285730B1s.LIZ("livesdk_paidlive_get_friend_ticket_page_show", this.f6908O);
        } else {
            FV();
        }
    }

    public final void FV() {
        View view;
        ConstraintLayout constraintLayout;
        TextView textView;
        TextView textView2;
        TextView textView3;
        ConstraintLayout constraintLayout2;
        this.P = true;
        ConstraintLayout constraintLayout3 = this.w;
        if (constraintLayout3 == null || (view = this.e) == null || (constraintLayout = this.v) == null || (textView = this.h) == null || (textView2 = this.k) == null || (textView3 = this.f) == null || (constraintLayout2 = this.z) == null) {
            return;
        }
        GV(view);
        GV(textView2);
        GV(textView);
        GV(this.j);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout3);
        constraintSet.connect(constraintLayout.getId(), 3, textView3.getId(), 4, (int) C1621630sBy.LIZIZ(35.0f));
        constraintSet.applyTo(constraintLayout3);
        constraintLayout2.setVisibility(0);
        constraintLayout2.addView(this.e, new ConstraintLayout.LayoutParams((int) C1621630sBy.LIZIZ(44.0f), (int) C1621630sBy.LIZIZ(44.0f)));
        constraintLayout2.addView(textView, new ConstraintLayout.LayoutParams(-2, -2));
        constraintLayout2.addView(textView2, new ConstraintLayout.LayoutParams(-2, -2));
        textView.setTextSize(0, C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070cdf));
        textView.setTextColor(-1);
        textView2.setTextSize(0, C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070cde));
        textView2.setTextColor(-1);
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayout2);
        constraintSet2.connect(view.getId(), 1, constraintLayout2.getId(), 1, (int) C1621630sBy.LIZIZ(16.0f));
        constraintSet2.connect(view.getId(), 3, constraintLayout2.getId(), 3, (int) C1621630sBy.LIZIZ(12.0f));
        constraintSet2.applyTo(constraintLayout2);
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(constraintLayout2);
        constraintSet3.connect(textView.getId(), 1, view.getId(), 2, (int) C1621630sBy.LIZIZ(10.0f));
        constraintSet3.connect(textView.getId(), 3, view.getId(), 3);
        constraintSet3.applyTo(constraintLayout2);
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af0f));
        }
        ConstraintSet constraintSet4 = new ConstraintSet();
        constraintSet4.clone(constraintLayout2);
        constraintSet4.connect(textView2.getId(), 1, view.getId(), 2, (int) C1621630sBy.LIZIZ(10.0f));
        constraintSet4.connect(textView2.getId(), 4, view.getId(), 4);
        constraintSet4.applyTo(constraintLayout2);
        if (!this.C) {
            String strVV = vV();
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            byte[] bytes = strVV.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            iLiveShareService.getQrCodeFromUrl(11, strEncodeToString, "", new ALambdaS890S0100000_6(this, 648));
        }
        ConstraintLayout constraintLayout4 = this.x;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        TextView textView5 = this.o;
        if (textView5 != null) {
            GV(textView5);
            constraintLayout3.addView(textView5, new ConstraintLayout.LayoutParams((int) C1621630sBy.LIZIZ(240.0f), (int) C1621630sBy.LIZIZ(44.0f)));
            ConstraintSet constraintSet5 = new ConstraintSet();
            constraintSet5.clone(constraintLayout3);
            constraintSet5.connect(textView5.getId(), 3, constraintLayout.getId(), 4, (int) C1621630sBy.LIZIZ(8.0f));
            constraintSet5.LIZJ(textView5.getId());
            constraintSet5.applyTo(constraintLayout3);
            textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ae7e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.share.ShareTicketFragment$onTicketTaken$8$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ShareTicketFragment$onTicketTaken$8$2.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ShareTicketFragment$onTicketTaken$8$2 shareTicketFragment$onTicketTaken$8$2, View view2) {
                    String simpleName;
                    shareTicketFragment$onTicketTaken$8$2.getClass();
                    C285730B1s.LIZ("livesdk_paidlive_get_free_ticket_pic_save_click", shareTicketFragment$onTicketTaken$8$2.a.f6908O);
                    final ShareTicketFragment shareTicketFragment = shareTicketFragment$onTicketTaken$8$2.a;
                    final ALambdaS837S0100000_6 aLambdaS837S0100000_6 = new ALambdaS837S0100000_6(shareTicketFragment, 225);
                    if (!shareTicketFragment.B) {
                        if (shareTicketFragment.D && shareTicketFragment.C && shareTicketFragment.E) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                shareTicketFragment.uV(aLambdaS837S0100000_6);
                            } else {
                                Activity activityLIZ = C1295704vQ.LIZ(shareTicketFragment.getContext());
                                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                                new C21244117y8(activityLIZ).LIZJ(new InterfaceC1774330wAG() { // from class: X.0BU8
                                    @Override // X.InterfaceC1774330wAG
                                    public final void LIZ(String... permissions) {
                                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                                        ToastUtil.centerToast(R.string.__res_0x7f11ae7d);
                                    }

                                    @Override // X.InterfaceC1774330wAG
                                    public final void LIZJ(String... permissions) {
                                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                                        shareTicketFragment.uV(aLambdaS837S0100000_6);
                                    }
                                }, "android.permission.WRITE_EXTERNAL_STORAGE");
                            }
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f11ae7f);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(shareTicketFragment$onTicketTaken$8$2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.sha.ShareTicketFragment$onTicketTaken$8$2", "com_bytedance_android_livesdk_share_ShareTicketFragment$onTicketTaken$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view2 = this.s;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView6 = this.f6910t;
            if (textView6 != null) {
                textView6.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(this, 295));
            }
            LinearLayout linearLayout = this.p;
            if (linearLayout != null) {
                ConstraintSet constraintSet6 = new ConstraintSet();
                constraintSet6.clone(constraintLayout3);
                constraintSet6.connect(linearLayout.getId(), 3, textView5.getId(), 4);
                constraintSet6.LIZJ(linearLayout.getId());
                constraintSet6.applyTo(constraintLayout3);
            }
        }
        TextView textView7 = this.f;
        if (textView7 != null) {
            textView7.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b08c));
        }
        HSImageView hSImageView = this.e;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS40S0100000_2(this, 829));
        }
        TextView textView8 = this.h;
        if (textView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 828));
        }
    }

    public final void GV(View view) {
        ViewGroup viewGroup;
        ViewParent parent = null;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public final void HV(boolean z) {
        int i;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        if (viewGroup != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
        View view = this.d;
        if (view != null) {
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    public final void uV(Function0<Unit> function0) {
        HV(true);
        UtilityKotlinExtentionsKt.LJIIZILJ(4000L, false, false, new ALambdaS837S0100000_6(this, 224));
        this.B = true;
        this.F.add(Single.fromCallable(new ACallableS393S0100000_6(this, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (ShareTicketFragment) function0, (Function0<Unit>) 74), 410)));
    }

    public final void CV(String str, boolean z) {
        ConstraintLayout constraintLayout;
        if (z) {
            ToastUtil.centerToast(str);
        }
        HV(false);
        ConstraintLayout constraintLayout2 = this.w;
        if ((constraintLayout2 != null && constraintLayout2.getVisibility() == 0) || (constraintLayout = this.w) == null) {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        String string;
        String string2;
        Object obj;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3v);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0id_res_0x7f0aacb9);
        this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cp8);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_j_res_0x7f0abdcf);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.npw);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_i_res_0x7f0abdce);
        this.l = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.npo);
        this.f6909m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3et_res_0x7f0abf19);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3es_res_0x7f0abf18);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3di_res_0x7f0abee6);
        this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pd3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2h6_res_0x7f0ab951);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m7k);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nez);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xy_res_0x7f0aaf3c);
        this.f6910t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3lm_res_0x7f0ac031);
        this.u = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds2);
        this.v = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds3);
        this.x = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drw);
        this.y = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nel);
        this.z = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds4);
        this.A = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nik);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08651f);
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            LayoutParamExtensionsKt.LJIIJ(viewGroup, ScreenUtils.getScreenHeight());
            LayoutParamExtensionsKt.LJIILL(viewGroup, ScreenUtils.getScreenWidth());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04f2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1194104f2.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1194104f2 viewOnClickListenerC1194104f2, View view2) {
                    String simpleName;
                    viewOnClickListenerC1194104f2.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1194104f2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.sha.ShareTicketFragment$adjustLoadingSize$1$1", "com_bytedance_android_livesdk_share_ShareTicketFragment$adjustLoadingSize$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1713006gX.LIZLLL().getClass();
        LivePosterApiService livePosterApiService = (LivePosterApiService) LiveClient.get().getService(LivePosterApiService.class);
        if (livePosterApiService != null) {
            HV(true);
            ConstraintLayout constraintLayout = this.w;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            HashMap<String, String> map = new HashMap<>();
            Bundle arguments = getArguments();
            String str = "";
            if (arguments == null || (string3 = arguments.getString("ticketId")) == null) {
                string3 = "";
            }
            map.put("id", string3);
            map.put("id_type", ProfileManager.VERSION);
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string4 = arguments2.getString("secUid")) == null) {
                string4 = "";
            }
            map.put("from_user_sec_id", string4);
            ((InterfaceC918970Zue) livePosterApiService.queryPaidLiveViewRight(map).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 642), 410), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 643), 410));
            HashMap<String, String> map2 = new HashMap<>();
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (string5 = arguments3.getString("ticketId")) != null) {
                str = string5;
            }
            map2.put("ticket_id", str);
            ((InterfaceC918970Zue) livePosterApiService.queryShareTicketData(map2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 640), 410), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 641), 410));
        }
        Bundle arguments4 = getArguments();
        String string6 = null;
        if (arguments4 != null) {
            string = arguments4.getString("ticketId");
        } else {
            string = null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string6 = arguments5.getString("secUid");
        }
        C04YI c04yi = new C04YI();
        long jLongValue = 0;
        if (string != null) {
            try {
                jLongValue = Long.parseLong(string);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sha.sha176", "safstrtlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ALogger.e("ShareTicketFragment", e);
            }
            jLongValue = Long.valueOf(jLongValue).longValue();
        }
        c04yi.LIZ = jLongValue;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (string2 = arguments6.getString("roomId")) == null) {
            string2 = "0";
        }
        c04yi.LIZIZ = string2;
        C929640aBr.LIZIZ(c04yi);
        C929640aBr c929640aBr = C929640aBr.LIZIZ;
        Pair[] pairArr = new Pair[2];
        String str2 = "true";
        if (string == null) {
            obj = "true";
        } else {
            obj = "false";
        }
        pairArr[0] = TuplesKt.to("is_ticket_id_null", obj);
        if (string6 != null) {
            str2 = "false";
        }
        pairArr[1] = TuplesKt.to("is_sec_uid_null", str2);
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_TICKET_RECEIVE_TICKET_PAGE_SHOW, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, null, 28, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3beb, viewGroup, false);
    }
}
