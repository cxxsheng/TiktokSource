package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.AbstractC1860840yPn;
import X.AbstractC1860890yPs;
import X.C0ISB;
import X.C1373505Ja;
import X.C1736950vBy;
import X.C1747050vSG;
import X.C1754270vdu;
import X.C1857660yKf;
import X.C1858890yMe;
import X.C1859540yNh;
import X.C1860940yPx;
import X.C1860960yPz;
import X.C1861030yQ6;
import X.C1861080yQB;
import X.C1861090yQC;
import X.C1861210yQO;
import X.C1861220yQP;
import X.C1861260yQT;
import X.C1861270yQU;
import X.C1862280yS7;
import X.C1863050yTM;
import X.C1863310yTm;
import X.C1863320yTn;
import X.C1865690yXc;
import X.C1866560yZ1;
import X.C2030107qa;
import X.C2190708bO;
import X.C579300Mh3;
import X.C579310Mh4;
import X.InterfaceC1857730yKm;
import X.InterfaceC1862050yRk;
import Y.ACallableS31S1200000_36;
import Y.ATListenerS642S0100000_36;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalTopWindowUIExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSessionHintEmojiCountSettings;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public abstract class BaseSessionViewHolder extends RecyclerView.ViewHolder {
    public final String a;
    public final String b;
    public final String c;
    public final AppCompatTextView d;
    public final EllipsizeLayout e;
    public final AppCompatTextView f;
    public final AvatarImageView g;
    public final DmtTextView h;
    public final FrameLayout i;
    public final View j;
    public final View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> f10761m;
    public String n;
    public final SessionListLogicApi o;
    public final AtomicBoolean p;
    public final Lazy q;
    public final Lazy r;

    public abstract void i2(InterfaceC1857730yKm interfaceC1857730yKm);

    public GestureDetector p2() {
        return null;
    }

    public void u2() {
    }

    public void v2(InterfaceC1857730yKm sessionState) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
    }

    public String r2() {
        return this.n;
    }

    public String s2() {
        return this.n;
    }

    public void x2() {
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(2, 17.0f);
        }
    }

    public final void l2(InterfaceC1857730yKm sessionState) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0a));
        }
        String str = this.c;
        if (Intrinsics.areEqual(str, "mode_day")) {
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0b));
            }
        } else if (Intrinsics.areEqual(str, "mode_night") && (dmtTextView = this.h) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0c));
        }
        if (!TextUtils.isEmpty(sessionState.LJFF())) {
            InterfaceC1862050yRk bizSessionLegou = PlatformAbility.LIZIZ.getBizSessionLegou();
            String id = sessionState.getId();
            if (id == null) {
                id = "";
            }
            if (bizSessionLegou.LJIIIIZZ(id)) {
                DmtTextView dmtTextView4 = this.h;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(sessionState.LJFF());
                }
                DmtTextView dmtTextView5 = this.h;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(0);
                }
                v2(sessionState);
                return;
            }
        }
        DmtTextView dmtTextView6 = this.h;
        if (dmtTextView6 == null) {
            return;
        }
        dmtTextView6.setVisibility(8);
    }

    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMLog.i("onClick start");
        if (C1373505Ja.LIZIZ(v, 300L)) {
            IMLog.LIZJ("isDoubleClick session view ");
            return;
        }
        if (C1863310yTm.LJFF(this.b) && C1373505Ja.LIZ(500L)) {
            IMLog.LIZJ("isDoubleClick session view ");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", String.valueOf(getPosition()));
        linkedHashMap.put("enter_from", "message");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        linkedHashMap.put("message_page_from", C1863320yTn.LIZJ(this.b));
        if (C1863310yTm.LJFF(this.b)) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("current_tab", str);
        }
        if (this.p.get()) {
            Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.f10761m;
            if (function5 != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function5.invoke(itemView, this.g, Integer.valueOf(getAdapterPosition()), 2, linkedHashMap);
                return;
            }
            return;
        }
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function52 = this.f10761m;
        if (function52 == null) {
            return;
        }
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        function52.invoke(itemView2, v, Integer.valueOf(getAdapterPosition()), 1, linkedHashMap);
    }

    public static boolean q2(InterfaceC1857730yKm sessionState, UnreadState unreadState) {
        C1859540yNh c1859540yNh;
        boolean zContains;
        List<Integer> listLIZJ;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        ContentState content = sessionState.getContent();
        UnreadState.UnreadStyle unreadStyleLIZJ = null;
        if (content instanceof C1859540yNh) {
            c1859540yNh = (C1859540yNh) content;
        } else {
            c1859540yNh = null;
        }
        if (c1859540yNh != null && (listLIZJ = c1859540yNh.LIZJ()) != null) {
            zContains = listLIZJ.contains(15);
        } else {
            zContains = false;
        }
        if (!(sessionState instanceof C1857660yKf) || !zContains || ((C1857660yKf) sessionState).LJIIZILJ > 0) {
            return false;
        }
        if (unreadState != null) {
            unreadStyleLIZJ = unreadState.LIZJ();
        }
        if (unreadStyleLIZJ != UnreadState.UnreadStyle.Dot) {
            return false;
        }
        return true;
    }

    public final void j2(InterfaceC1857730yKm sessionState, int i) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        this.n = sessionState.getId();
        this.l = i;
        this.f10761m = sessionState.LIZ();
        SessionListLogicApi sessionListLogicApi = this.o;
        if (sessionListLogicApi != null) {
            String id = sessionState.getId();
            if (id == null) {
                id = "";
            }
            sessionListLogicApi.onBind(id, i);
        }
    }

    public static void w2(View view, View view2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        if (view2 != null) {
            layoutParams2 = view2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
            }
        }
    }

    public void m2(InterfaceC1857730yKm sessionState, int i) {
        String title;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        String str = this.c;
        if (Intrinsics.areEqual(str, "mode_day")) {
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601ac));
        } else if (Intrinsics.areEqual(str, "mode_night")) {
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601af));
        }
        AppCompatTextView appCompatTextView = this.d;
        if (((Boolean) this.r.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" : ");
            sb.append(sessionState.getTitle());
            title = StringBuilderCache.release(sb);
        } else {
            title = sessionState.getTitle();
        }
        appCompatTextView.setText(title);
    }

    public void t2(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            String str = this.n;
            Intrinsics.checkNotNull(str);
            iChatRoomServiceLIZIZ.LJLILLLLZI(str);
        }
        if (event.getAction() == 0) {
            int rawX = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            ABImStrangerBlockOptimize.LIZ.getClass();
            if (ABImStrangerBlockOptimize.LIZ()) {
                int x = (int) event.getX();
                int y = (int) event.getY();
                C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c1866560yZ1.getClass();
                C1866560yZ1.LJ(x, y, itemView);
            }
            AtomicBoolean atomicBoolean = this.p;
            C579300Mh3 c579300Mh3 = C579310Mh4.LIZJ;
            FrameLayout frameLayout = this.i;
            float x2 = event.getX();
            float y2 = event.getY();
            AhaUtil.Companion.getClass();
            Rect rect = new Rect(C1865690yXc.LIZ(11.0f), C1865690yXc.LIZ(3.0f), C1865690yXc.LIZ(4.0f), C1865690yXc.LIZ(3.0f));
            c579300Mh3.getClass();
            atomicBoolean.set(C579300Mh3.LIZIZ(frameLayout, rawX, rawY, x2, y2, rect));
        }
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    public void h2(InterfaceC1857730yKm sessionState, int i) {
        Integer numValueOf;
        String strLIZIZ;
        Integer numValueOf2;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        View view;
        UrlModel urlModelLIZLLL;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("position", Integer.valueOf(i));
        pairArr[1] = TuplesKt.to(MiPushMessage.KEY_TITLE, sessionState.getTitle());
        AppImageUri avatar = sessionState.getAvatar();
        ViewGroup.LayoutParams layoutParams = null;
        if (avatar != null && (urlModelLIZLLL = avatar.LIZLLL()) != null && (urlList = urlModelLIZLLL.getUrlList()) != null) {
            numValueOf = Integer.valueOf(urlList.size());
        } else {
            numValueOf = null;
        }
        pairArr[2] = TuplesKt.to("avatar", numValueOf);
        ContentState content = sessionState.getContent();
        if (content != null) {
            strLIZIZ = content.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr[3] = TuplesKt.to(MiPushMessage.KEY_CONTENT, strLIZIZ);
        pairArr[4] = TuplesKt.to("id", sessionState.getId());
        UnreadState unreadStateLIZIZ = sessionState.LIZIZ();
        if (unreadStateLIZIZ != null) {
            numValueOf2 = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
        } else {
            numValueOf2 = null;
        }
        pairArr[5] = TuplesKt.to("unreadCount", numValueOf2);
        UnreadState unreadStateLIZIZ2 = sessionState.LIZIZ();
        if (unreadStateLIZIZ2 != null) {
            unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
        } else {
            unreadStyleLIZJ = null;
        }
        pairArr[6] = TuplesKt.to("unreadStyle", unreadStyleLIZJ);
        IMLog2.LJIIJ(iMModuleTag, "BaseSessionViewHolder_bind with normal", MapsKt__MapsKt.mapOf(pairArr));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_BIND_BASE, new ALambdaS125S0201000_36(this, sessionState, i, 10), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_AVATAR, new ALambdaS561S0200000_36(this, sessionState, 122), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_TITLE, new ALambdaS125S0201000_36(this, sessionState, i, 11), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_HINT, new ALambdaS561S0200000_36(this, sessionState, 123), null);
        ImDropMonitor.LJFF(ActionType.TAB_BIND_TIME, new ALambdaS561S0200000_36(this, sessionState, 124), null);
        if (C1858890yMe.LIZ) {
            View view2 = this.j;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            String str = this.c;
            if (Intrinsics.areEqual(str, "mode_day")) {
                View view3 = this.j;
                if (view3 != null) {
                    view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06019d));
                }
            } else if (Intrinsics.areEqual(str, "mode_night") && (view = this.j) != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06019c));
            }
            View view4 = this.j;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        if (Intrinsics.areEqual(this.a, "top_window") && ABImGlobalTopWindowUIExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams2);
            FrameLayout frameLayout = this.i;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
            float f = 48;
            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams3);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public void k2(InterfaceC1857730yKm sessionState, Context context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1862280yS7.LJFF) {
            return;
        }
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0d));
        String str = this.c;
        if (Intrinsics.areEqual(str, "mode_day")) {
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0e));
        } else if (Intrinsics.areEqual(str, "mode_night")) {
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f0f));
        }
        ContentState content = sessionState.getContent();
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setTypeface(Typeface.defaultFromStyle(0));
        }
        if (content != null && !content.LIZ().isEmpty()) {
            final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content.LIZIZ());
            int i = 0;
            for (AbstractC1860890yPs abstractC1860890yPs : content.LIZ()) {
                if (abstractC1860890yPs instanceof C1860960yPz) {
                    if (i <= ((Number) ImSessionHintEmojiCountSettings.LIZ.getValue()).intValue()) {
                        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
                        C1860960yPz c1860960yPz = (C1860960yPz) abstractC1860890yPs;
                        Drawable drawableTryGetTc21Emoji = EmojiServiceProxy.get().tryGetTc21Emoji(context, c1860960yPz.LIZJ());
                        if (drawableTryGetTc21Emoji != null || (drawableTryGetTc21Emoji = smartAdapter.getRealDrawable(context, c1860960yPz.LIZJ())) != null) {
                            int lineHeight = this.f.getLineHeight();
                            drawableTryGetTc21Emoji.setBounds(0, 0, (int) ((lineHeight * ((drawableTryGetTc21Emoji.getIntrinsicWidth() + 0.0f) / drawableTryGetTc21Emoji.getIntrinsicHeight())) + 0.5f), lineHeight);
                            spannableStringBuilder.setSpan(new EmojiSpan(drawableTryGetTc21Emoji, Integer.valueOf(abstractC1860890yPs.LIZ() - abstractC1860890yPs.LIZIZ()), ((C1860960yPz) abstractC1860890yPs).LIZJ(), "SessionHintHelper-checkEmoji1"), abstractC1860890yPs.LIZIZ(), abstractC1860890yPs.LIZ(), 33);
                            i++;
                        }
                    }
                } else if (abstractC1860890yPs instanceof C1863050yTM) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((C1863050yTM) abstractC1860890yPs).LIZJ()), abstractC1860890yPs.LIZIZ(), abstractC1860890yPs.LIZ(), 33);
                } else if (abstractC1860890yPs instanceof C1861030yQ6) {
                    spannableStringBuilder.setSpan(new C2190708bO(context, ((C1861030yQ6) abstractC1860890yPs).LIZJ()), abstractC1860890yPs.LIZIZ(), abstractC1860890yPs.LIZ(), 33);
                } else if (abstractC1860890yPs instanceof C1860940yPx) {
                    final C1860940yPx c1860940yPx = (C1860940yPx) abstractC1860890yPs;
                    final C2190708bO c2190708bO = new C2190708bO(new ColorDrawable(0));
                    spannableStringBuilder.setSpan(c2190708bO, c1860940yPx.LIZIZ(), c1860940yPx.LIZ(), 33);
                    final String str2 = this.n;
                    ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(c1860940yPx.LIZLLL()));
                    ConsumerC consumerC = new ConsumerC() { // from class: X.0yPt
                        @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                        public final void accept(Object obj) {
                            Bitmap bitmap = (Bitmap) obj;
                            if (C196600iX.LIZ && !Intrinsics.areEqual(str2, this.n)) {
                                IMLog.LIZJ("hint reuse 1!");
                                return;
                            }
                            if (bitmap == null) {
                                return;
                            }
                            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                            ImageSpan imageSpan = c2190708bO;
                            C1860940yPx c1860940yPx2 = c1860940yPx;
                            String str3 = str2;
                            BaseSessionViewHolder baseSessionViewHolder = this;
                            spannableStringBuilder2.removeSpan(imageSpan);
                            CenterImageSpan centerImageSpan = new CenterImageSpan(new BitmapDrawable(bitmap));
                            centerImageSpan.LIZ(c1860940yPx2.LJ(), c1860940yPx2.LIZJ());
                            spannableStringBuilder2.setSpan(centerImageSpan, c1860940yPx2.LIZIZ(), c1860940yPx2.LIZ(), 33);
                            Task.call(new ACallableS31S1200000_36(baseSessionViewHolder, str3, spannableStringBuilder2, 1), Task.UI_THREAD_EXECUTOR);
                        }
                    };
                    imFrescoUtils.getClass();
                    ImFrescoUtils.LIZLLL(0, 0, consumerC, urlModel, "BaseSessionViewHolder");
                } else if (abstractC1860890yPs instanceof C1861260yQT) {
                    if (abstractC1860890yPs.LIZIZ() >= 0 && abstractC1860890yPs.LIZ() <= spannableStringBuilder.length()) {
                        spannableStringBuilder.setSpan(C1747050vSG.LIZ(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198), 10, false, false), abstractC1860890yPs.LIZIZ(), abstractC1860890yPs.LIZ(), 33);
                    }
                } else if (abstractC1860890yPs instanceof C1861270yQU) {
                    if (abstractC1860890yPs.LIZIZ() >= 0 && abstractC1860890yPs.LIZ() <= spannableStringBuilder.length()) {
                        spannableStringBuilder.setSpan(new StyleSpan(1), abstractC1860890yPs.LIZIZ(), abstractC1860890yPs.LIZ(), 33);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            this.f.setText(spannableStringBuilder);
            v2(sessionState);
            return;
        }
        AppCompatTextView appCompatTextView = this.f;
        if (content == null || (strLIZIZ = content.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        appCompatTextView.setText(strLIZIZ);
        v2(sessionState);
    }

    public void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("position", Integer.valueOf(i));
        pairArr[1] = TuplesKt.to(MiPushMessage.KEY_TITLE, sessionState.getTitle());
        UnreadState unreadStateLIZIZ = sessionState.LIZIZ();
        UnreadState.UnreadStyle unreadStyleLIZJ = null;
        if (unreadStateLIZIZ != null) {
            numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
        } else {
            numValueOf = null;
        }
        pairArr[2] = TuplesKt.to("unreadCount", numValueOf);
        UnreadState unreadStateLIZIZ2 = sessionState.LIZIZ();
        if (unreadStateLIZIZ2 != null) {
            unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
        }
        pairArr[3] = TuplesKt.to("unreadStyle", unreadStyleLIZJ);
        IMLog2.LJIIJ(iMModuleTag, "BaseSessionViewHolder_bindWithPayload bindWithPayload", MapsKt__MapsKt.mapOf(pairArr));
        j2(sessionState, i);
        if (payloads.contains(C1861090yQC.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with content");
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            k2(sessionState, context);
        }
        if (payloads.contains(C1861220yQP.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with title");
            m2(sessionState, i);
        }
        if (payloads.contains(C1861080yQB.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with avatar");
            i2(sessionState);
        }
        if (payloads.contains(C1861210yQO.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with time desc");
            l2(sessionState);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSessionViewHolder(View itemView, String str, String str2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = str;
        this.b = str2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String str3 = "mode_default";
        if (!platformAbility.getBizSessionLegou().LIZJ()) {
            if (!platformAbility.getBizSessionLegou().supportDarkMode()) {
                str3 = "mode_day";
            } else if (C1863310yTm.LJFF(str2)) {
                str3 = "mode_night";
            } else {
                DefaultMessageTabFlavorService.LJIJI().LJIILL();
            }
        }
        this.c = str3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = appCompatTextView;
        this.e = (EllipsizeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xvu);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = appCompatTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.g = avatarImageView;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0j8_res_0x7f0aad00);
        this.h = dmtTextView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.beh);
        this.i = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.o = (SessionListLogicApi) RipsDslKt.getRipsService(context, SessionListLogicApi.class, str, RipsScene.SessionList);
        this.p = new AtomicBoolean(false);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 321));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS642S0100000_36(this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.0yQ2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.onClick(v);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.053X
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C053X.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C053X c053x, View v) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c053x.toString());
                        sb.append(',');
                        if (v == null) {
                            simpleName = null;
                        } else {
                            simpleName = v.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.vh.BaseSessionViewHolder$initListener$3", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_list_vh_BaseSessionViewHolder$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c053x.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                BaseSessionViewHolder baseSessionViewHolder = c053x.a;
                Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = baseSessionViewHolder.f10761m;
                if (function5 != null) {
                    View itemView2 = baseSessionViewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    function5.invoke(itemView2, v, Integer.valueOf(baseSessionViewHolder.getAdapterPosition()), 0, MapsKt__MapsKt.emptyMap());
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (!C0ISB.LIZIZ.LJ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().height = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getContext(), 72.0f);
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(2, 16.0f);
            }
            C2030107qa.LIZ(frameLayout, Float.valueOf(66.0f), Float.valueOf(66.0f));
            C2030107qa.LIZ(avatarImageView, Float.valueOf(56.0f), Float.valueOf(56.0f));
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(2, 14.0f);
            }
            if (dmtTextView != null) {
                dmtTextView.setTextSize(2, 14.0f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins((int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext(), 86.0f), 0, 0, 0);
                }
            }
            if (appCompatTextView != null) {
                appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
            }
        }
        x2();
        if (platformAbility.getBizSessionLegou().LJIILL()) {
            C2030107qa.LIZ(avatarImageView, Float.valueOf(48.0f), Float.valueOf(48.0f));
        }
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(590));
    }
}
