package com.ss.android.ugc.aweme.im.search.ui;

import X.AbstractC1857300yK5;
import X.AbstractC1857320yK7;
import X.AbstractC1859050yMu;
import X.C0FEA;
import X.C0FF8;
import X.C0LKR;
import X.C1435805cv;
import X.C1511405p7;
import X.C15NY;
import X.C1720520ulT;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1849310y7C;
import X.C1849320y7D;
import X.C1857200yJv;
import X.C1857240yJz;
import X.C1857330yK8;
import X.C1857370yKC;
import X.C1857550yKU;
import X.C1858640yMF;
import X.C1859830yOA;
import X.C1859880yOF;
import X.C1859940yOL;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C546620LPd;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C559670LqU;
import X.C562980Lvp;
import X.InterfaceC1721510un4;
import X.InterfaceC1857730yKm;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS73S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImRecentSearchDeleteNotInGroup;
import com.ss.android.ugc.aweme.im.abtest.ImSearchEnterChatMob;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchHistoryViewModel;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMResourceOpt;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SearchResultContactVH extends RecyclerView.ViewHolder {
    public final int A;
    public final int B;
    public final int C;
    public IMUser D;
    public String E;
    public Integer F;
    public int G;
    public final Map<String, String> H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10886J;
    public InterfaceC1721510un4 K;
    public final View a;
    public final C1857330yK8 b;
    public final Lazy c;
    public final ViewGroup d;
    public final AvatarImageView e;
    public final View f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f10887m;
    public final DmtTextView n;
    public final DmtTextView o;
    public final ImageView p;
    public final DmtTextView q;
    public final View r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1861020yQ5 f10888t;
    public final FrameLayout u;
    public final TextView v;
    public final ImSearchViewModel w;
    public final ImSearchHistoryViewModel x;
    public AbstractC1857320yK7 y;
    public int z;

    /* JADX WARN: Code restructure failed: missing block: B:285:0x0795, code lost:
    
        if (r1.intValue() <= 5) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0797, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x07d1, code lost:
    
        if (r1.getOnline() == true) goto L286;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x063e  */
    /* JADX WARN: Type inference failed for: r13v5, types: [X.0un4] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v183, types: [android.view.View, com.ss.android.ugc.aweme.base.ui.AvatarImageView] */
    /* JADX WARN: Type inference failed for: r1v206, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v207, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r22v0, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v21, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(X.AbstractC1857320yK7 r23, int r24, X.C1857330yK8 r25) {
        /*
            Method dump skipped, instructions count: 2361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH.k2(X.0yK7, int, X.0yK8):void");
    }

    public static boolean C2() {
        if (C1859940yOL.LIZ().LIZ() == null) {
            return true;
        }
        C1859830yOA.LJIIIIZZ().getClass();
        if (C1859830yOA.LJII("csb_box") == null) {
            C1859880yOF.LIZLLL(C1859940yOL.LIZ().LIZ(), "transformCSBBoxSession");
            C1859830yOA.LJIIIIZZ().getClass();
            if (C1859830yOA.LJII("csb_box") == null) {
                IMLog.i("create csb box session failed");
                return false;
            }
        }
        return true;
    }

    public final String r2() {
        C559670LqU c559670LqU;
        AbstractC1857320yK7 abstractC1857320yK7 = this.y;
        if (abstractC1857320yK7 instanceof C1857240yJz) {
            return "message_search_contact_person";
        }
        if (abstractC1857320yK7 instanceof C559670LqU) {
            if ((abstractC1857320yK7 instanceof C559670LqU) && (c559670LqU = (C559670LqU) abstractC1857320yK7) != null && c559670LqU.LJIJ) {
                return "message_search_more_chat";
            }
            return "message_search_chat_record";
        }
        return "";
    }

    public final void v2() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("enter_method", "click_im_search_result");
        c1849320y7D.LJIL(this.G, "is_online");
        c1849320y7D.LJIL(this.I, "is_rec_search");
        C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
    }

    public final void x2() {
        ChatRoomEnterType chatRoomEnterType;
        IMUser iMUser = this.D;
        String str = this.E;
        boolean z = false;
        if (iMUser != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("searchVHInsertOrUpdateSearchHistory(false, ");
            sb.append(str);
            sb.append(", ");
            sb.append(iMUser);
            sb.append(')');
            IMLog.i(StringBuilderCache.release(sb));
            w2(iMUser, str, false);
            this.H.put("enter_from_search", "click_im_search_result");
            String str2 = "";
            if (IMUserExtKt.LJFF(iMUser, true)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("format_enter_from", "message");
                    jSONObject.put("format_enter_method", "chat_cell");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    try {
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    } catch (Throwable th) {
                        th = th;
                        str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.ui.sea447", "senmsbutcloff", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context context = this.q.getContext();
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                        c0lkr.LIZIZ = iMUser.getUid();
                        c0lkr.LJI = "message";
                        c0lkr.LJII = "click_im_search_result";
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                        businessExtra.setExtraJson(str2);
                        j2(businessExtra);
                        c0lkr.LJIIIIZZ = businessExtra;
                        c0lkr.LIZIZ(this.H);
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            IChatRoomService iChatRoomServiceLIZIZ2 = C1754270vdu.LIZIZ();
            Context context2 = this.q.getContext();
            C0LKR c0lkr2 = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr2.LIZIZ = iMUser.getUid();
            c0lkr2.LJI = "message";
            c0lkr2.LJII = "click_im_search_result";
            EnterChatParamsV2.BusinessExtra businessExtra2 = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra2.setExtraJson(str2);
            j2(businessExtra2);
            c0lkr2.LJIIIIZZ = businessExtra2;
            c0lkr2.LIZIZ(this.H);
            iChatRoomServiceLIZIZ2.LJJLIIIJJI(context2, c0lkr2.LIZ(), null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("searchVHInsertOrUpdateSearchHistory(true, ");
        sb2.append(str);
        sb2.append(", null)");
        IMLog.i(StringBuilderCache.release(sb2));
        Integer num = this.F;
        if (num != null) {
            if (num.intValue() == 3) {
                z = true;
            }
            String strValueOf = String.valueOf(C1754620veT.LJ(this.E));
            if (z) {
                w2(null, str, true);
                chatRoomEnterType = ChatRoomEnterType.TypeGroup;
            } else {
                C0FF8 c0ff8 = new C0FF8();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "SearchResultContactVH-sendMsgButtonClickOffline";
                userRequestParam.LIZ = strValueOf;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS920S0100000_36(this, 442));
                chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            }
            this.H.put("enter_from_search", "click_im_search_result");
            IChatRoomService iChatRoomServiceLIZIZ3 = C1754270vdu.LIZIZ();
            Context context3 = this.q.getContext();
            C0LKR c0lkr3 = new C0LKR(chatRoomEnterType.getIntValue());
            c0lkr3.LIZLLL = this.E;
            c0lkr3.LIZIZ = strValueOf;
            c0lkr3.LJI = "message";
            c0lkr3.LJII = "click_im_search_result";
            c0lkr3.LIZIZ(this.H);
            i2(c0lkr3, this.H);
            iChatRoomServiceLIZIZ3.LJJLIIIJJI(context3, c0lkr3.LIZ(), null);
            return;
        }
        C559630LqQ.LJI(new IllegalStateException("currentChatType null"), false, false, 14);
    }

    public final void h2(final C1857200yJv c1857200yJv) {
        TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0yJu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZIZ;
                ImSearchHistoryViewModel imSearchHistoryViewModel = this.a.x;
                if (imSearchHistoryViewModel != null) {
                    C1857200yJv item = c1857200yJv;
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (!ImRecentSearchDeleteNotInGroup.LIZ() || item.LJII() != 2 || (strLIZIZ = item.LIZIZ()) == null || !imSearchHistoryViewModel.b.contains(strLIZIZ)) {
                        int iIndexOf = imSearchHistoryViewModel.a.indexOf(item);
                        if (iIndexOf >= 0) {
                            imSearchHistoryViewModel.Zk1(iIndexOf);
                        } else if (item.LIZ()) {
                            if (imSearchHistoryViewModel.a.size() >= 8) {
                                imSearchHistoryViewModel.a.remove(7);
                            }
                            imSearchHistoryViewModel.a.add(0, item);
                            C1853530yE0.LJ(new ArrayList(imSearchHistoryViewModel.a));
                        }
                    }
                }
                EventBusWrapper.postSticky(new C1717550ugg());
            }
        }, 1000L);
    }

    public final void j2(EnterChatParamsV2.BusinessExtra businessExtra) {
        if (ImSearchEnterChatMob.LIZ()) {
            businessExtra.setExtStatus(Integer.valueOf(this.G));
            this.H.put("online_dot", String.valueOf(this.G));
        }
    }

    public final void z2(boolean z) {
        GenericDraweeHierarchy hierarchy = this.e.getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(z);
        hierarchy.setRoundingParams(roundingParams);
    }

    public static Pair s2(AbstractC1857320yK7 abstractC1857320yK7) {
        String secUid = null;
        if (abstractC1857320yK7 instanceof C1857240yJz) {
            C1857240yJz c1857240yJz = (C1857240yJz) abstractC1857320yK7;
            String str = c1857240yJz.LJ;
            IMUser iMUser = c1857240yJz.LJI;
            if (iMUser != null) {
                secUid = iMUser.getSecUid();
            }
            return new Pair(str, secUid);
        }
        if (abstractC1857320yK7 instanceof C559670LqU) {
            C559670LqU c559670LqU = (C559670LqU) abstractC1857320yK7;
            return new Pair(c559670LqU.LJIIJ, c559670LqU.LJIIJJI);
        }
        return new Pair(null, null);
    }

    public final void A2(C1857240yJz c1857240yJz) {
        long jLongValue = c1857240yJz.LJIIJ;
        IMUser iMUser = c1857240yJz.LJI;
        if (iMUser != null) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            Long lLJIIJJI = UserActiveStatusManager.LJIIJJI(iMUser);
            if (lLJIIJJI != null) {
                jLongValue = lLJIIJJI.longValue();
            } else {
                jLongValue = c1857240yJz.LJIIJ;
            }
        }
        if (UserActiveStatusManager.LJJIFFI(jLongValue).getFirst().booleanValue()) {
            this.f.setVisibility(0);
            this.G = 1;
            q2(true);
        } else {
            this.f.setVisibility(8);
            this.G = 0;
            q2(false);
        }
    }

    public final void l2(IMUser iMUser) {
        ImageView imageView;
        if (iMUser != null && IMUserExtKt.LJFF(iMUser, true)) {
            FrameLayout frameLayout = this.u;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView = this.v;
            if (textView != null) {
                textView.setVisibility(0);
            }
            SingleAIDoubleHelper.LIZIZ(iMUser.getUid(), new ALambdaS920S0100000_36(this, 440));
            Context context = this.itemView.getContext();
            FrameLayout frameLayout2 = this.u;
            if (frameLayout2 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.beb);
            } else {
                imageView = null;
            }
            C562980Lvp.LIZ(context, imageView);
            return;
        }
        FrameLayout frameLayout3 = this.u;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
        TextView textView2 = this.v;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void q2(boolean z) {
        if (z) {
            this.G = 1;
            this.q.setBackgroundResource(R.drawable.im_friends_bg_send_msg_online);
            DmtTextView dmtTextView = this.q;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.__res_0x7f060fa4));
        } else {
            this.G = 0;
            this.q.setBackgroundResource(R.drawable.im_friends_bg_send_msg);
            DmtTextView dmtTextView2 = this.q;
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView2.getContext().getResources(), R.color.TextPrimary));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS73S0100000_36(this, 65));
    }

    public final void t2(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) == null) {
            return;
        }
        if (this.f10888t == null) {
            this.f10888t = C20553215Nv.LIZIZ.LJIILLIIL();
        }
        StreakUIConfigParams.Companion.getClass();
        C1849310y7C c1849310y7C = new C1849310y7C();
        c1849310y7C.LIZ.setIconWidth(14);
        c1849310y7C.LIZ.setIconHeight(18);
        c1849310y7C.LIZ.setIcon2TextMargin(2);
        c1849310y7C.LIZ.setTextSizeDp(14);
        C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, "message_search", false, c1849310y7C.LIZ, 32);
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.f10888t;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(0);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.f10888t;
        if (interfaceC1861020yQ52 != null) {
            interfaceC1861020yQ52.LIZ(c15ny);
        }
    }

    public final void u2(String str) {
        boolean z = false;
        z2(false);
        if (str != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.e);
            c555440Ljf.LIZ.LIZLLL = str;
            c555440Ljf.LIZ("cause_SearchResultContactVH");
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.e.getContext(), R.drawable.im_ic_img_signin_defaultavatar);
            if (ABIMResourceOpt.LIZ() && C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache()) {
                z = true;
            }
            c555440Ljf.LIZ.setUsePrivate(z);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.e);
        frescoLoadParams.setCallerId("cause_SearchResultContactVH");
        frescoLoadParams.LJ = R.drawable.im_ic_img_signin_defaultavatar;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void p2(AbstractC1857300yK5 abstractC1857300yK5) {
        AppImageUri avatar;
        SpannableStringBuilder spannableStringBuilderLJIIIIZZ;
        AppImageUri appImageUriLIZJ;
        AppImageUri avatar2;
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ;
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ2;
        this.F = -1;
        SessionInteract sessionInteract = abstractC1857300yK5.LIZLLL;
        String strLJIIIZ = null;
        if (sessionInteract != null && (interfaceC1857730yKmLJIIJ2 = sessionInteract.LJIIJ()) != null) {
            avatar = interfaceC1857730yKmLJIIJ2.getAvatar();
        } else {
            avatar = null;
        }
        if (avatar != null) {
            z2(true);
            AvatarImageView avatarImageView = this.e;
            SessionInteract sessionInteract2 = abstractC1857300yK5.LIZLLL;
            if (sessionInteract2 != null && (interfaceC1857730yKmLJIIJ = sessionInteract2.LJIIJ()) != null) {
                avatar2 = interfaceC1857730yKmLJIIJ.getAvatar();
            } else {
                avatar2 = null;
            }
            Intrinsics.checkNotNull(avatar2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.model.AppImageUri");
            ImFrescoHelper.LJJIIZ(avatarImageView, avatar2, "SearchResultContactVH");
        }
        AbstractC1859050yMu abstractC1859050yMu = abstractC1857300yK5.LIZJ;
        if (abstractC1859050yMu != null && abstractC1859050yMu.LIZJ() != null) {
            z2(true);
            AvatarImageView avatarImageView2 = this.e;
            AbstractC1859050yMu abstractC1859050yMu2 = abstractC1857300yK5.LIZJ;
            if (abstractC1859050yMu2 != null) {
                appImageUriLIZJ = abstractC1859050yMu2.LIZJ();
            } else {
                appImageUriLIZJ = null;
            }
            Intrinsics.checkNotNull(appImageUriLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.model.AppImageUri");
            ImFrescoHelper.LJJIIZ(avatarImageView2, appImageUriLIZJ, "SearchResultContactVH");
        }
        this.f10887m.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder = abstractC1857300yK5.LIZ;
        if (spannableStringBuilder == null) {
            SessionInteract sessionInteract3 = abstractC1857300yK5.LIZLLL;
            if (sessionInteract3 != null) {
                InterfaceC1857730yKm interfaceC1857730yKmLJIIJ3 = sessionInteract3.LJIIJ();
                if (interfaceC1857730yKmLJIIJ3 != null) {
                    strLJIIIZ = interfaceC1857730yKmLJIIJ3.getTitle();
                }
                spannableStringBuilderLJIIIIZZ = SearchUtils.LJIIIIZZ(strLJIIIZ, 0, this.w.e, this.A, 0, 96);
            } else {
                AbstractC1859050yMu abstractC1859050yMu3 = abstractC1857300yK5.LIZJ;
                if (abstractC1859050yMu3 != null) {
                    strLJIIIZ = abstractC1859050yMu3.LJIIIZ();
                }
                spannableStringBuilderLJIIIIZZ = SearchUtils.LJIIIIZZ(strLJIIIZ, 0, this.w.e, this.A, 0, 96);
            }
            abstractC1857300yK5.LIZ = spannableStringBuilderLJIIIIZZ;
            this.i.setText(spannableStringBuilderLJIIIIZZ);
            return;
        }
        this.i.setText(spannableStringBuilder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r0.intValue() <= 5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        r6.G = 1;
        r6.f.setVisibility(0);
        q2(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        if (r0.intValue() <= 5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
    
        if (r0 != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f3, code lost:
    
        if (r0.intValue() <= 5) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(X.C559670LqU r7) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH.o2(X.0LqU):void");
    }

    public final void D2(IMUser iMUser, String str) {
        String uid;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, C1857550yKU.LIZ().getUid())) {
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.f10888t;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
                return;
            }
            return;
        }
        t2(str);
    }

    public final void i2(C0LKR c0lkr, Map<String, String> map) {
        if (ImSearchEnterChatMob.LIZ()) {
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setExtStatus(Integer.valueOf(this.G));
            map.put("online_dot", String.valueOf(this.G));
            c0lkr.LJIIIIZZ = businessExtra;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultContactVH(View rootView, C1857330yK8 adpater) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adpater, "adpater");
        this.a = rootView;
        this.b = adpater;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(338));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4l4_res_0x7f0ac68f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dtt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dts);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dfx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f_g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.divide_line);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zcr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f10887m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3p__res_0x7f0ac0ec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0j8_res_0x7f0aad00);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a3__res_0x7f0a0b53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cnv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rl__res_0x7f0a7486);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0j9_res_0x7f0aad01);
        this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bea);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ack);
        Context context = rootView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.w = (ImSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(ImSearchViewModel.class);
        this.A = 20;
        this.B = 23;
        this.C = 32;
        this.H = new LinkedHashMap();
        this.I = 1;
        C1511405p7.LIZIZ(viewGroup);
        C1720520ulT.LJ(4.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        Activity[] activityStack = ActivityStack.getActivityStack();
        int length = activityStack.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                Activity activity = activityStack[length];
                if (activity instanceof ImSearchActivity) {
                    this.x = (ImSearchHistoryViewModel) ViewModelProviders.of((FragmentActivity) activity).get(ImSearchHistoryViewModel.class);
                    break;
                } else if (i < 0) {
                    break;
                } else {
                    length = i;
                }
            }
        }
        if (IMMsgTabUIOptExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = this.l.getLayoutParams();
            AhaUtil.Companion.getClass();
            layoutParams2.height = C1865690yXc.LIZ(0.5f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS73S0100000_36(this, 63));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS73S0100000_36(this, 64));
        DmtTextView dmtTextView = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.q.getText());
        sb.append(", ");
        sb.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(dmtTextView, StringBuilderCache.release(sb));
    }

    public final void w2(IMUser iMUser, String str, boolean z) {
        C1857200yJv c1857200yJvLIZIZ;
        if (z) {
            if (str == null) {
                C559630LqQ.LJI(new IllegalArgumentException("currentConversationId null"), false, false, 14);
                return;
            }
            c1857200yJvLIZIZ = C1857370yKC.LIZ(str);
        } else if (iMUser == null) {
            C559630LqQ.LJI(new IllegalArgumentException("currentImUser null"), false, false, 14);
            return;
        } else {
            Intrinsics.checkNotNull(iMUser);
            c1857200yJvLIZIZ = C1857370yKC.LIZIZ(iMUser.getUid(), iMUser.getSecUid());
        }
        h2(c1857200yJvLIZIZ);
    }

    public final void m2(int i, int i2, String str, String str2) {
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        ImSearchViewModel imSearchViewModel = this.w;
        int i3 = imSearchViewModel.a;
        if (i3 == 0) {
            if (imSearchViewModel.dl1(i) == 0) {
                this.g.setVisibility(0);
                this.g.setText(str);
                C546620LPd<? extends AbstractC1857320yK7> c546620LPdBl1 = this.w.bl1(i2);
                if (c546620LPdBl1 != null && c546620LPdBl1.LJIIIZ) {
                    this.h.setVisibility(0);
                    this.h.setText(str2);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != i2 || i != 0) {
            return;
        }
        this.g.setText(str);
    }
}
