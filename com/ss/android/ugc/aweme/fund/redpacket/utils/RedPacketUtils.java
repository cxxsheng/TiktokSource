package com.ss.android.ugc.aweme.fund.redpacket.utils;

import X.C0FF8;
import X.C0HQ8;
import X.C0MRZ;
import X.C14VC;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1900090zR6;
import X.C1AZ2;
import X.C2185541AYr;
import X.C23435090c;
import X.C559630LqQ;
import X.C568800MCl;
import X.InterfaceC2247151Cqc;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketBusinessCode;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSpecialCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class RedPacketUtils {
    public static final RedPacketUtils LIZ = new RedPacketUtils();
    public static final Typeface LIZIZ;
    public static final Typeface LIZJ;
    public static final SharedPreferences LIZLLL;
    public static WeakReference<C14VC> LJ;

    @JvmStatic
    public static final void LJIIL() {
        String simpleName;
        C14VC c14vc;
        C14VC c14vc2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptVerifyResult callback: ");
        WeakReference<C14VC> weakReference = LJ;
        if (weakReference != null && (c14vc2 = weakReference.get()) != null) {
            simpleName = c14vc2.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        C0MRZ.LIZJ("RedPacketUtils", StringBuilderCache.release(sb));
        WeakReference<C14VC> weakReference2 = LJ;
        if (weakReference2 != null && (c14vc = weakReference2.get()) != null) {
            c14vc.LJFF(null, false, false, false);
        }
        LJ = null;
    }

    static {
        Typeface font;
        Typeface font2;
        try {
            font = ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090022);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.RedPacketUtils", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            font = Typeface.DEFAULT;
        }
        LIZIZ = font;
        try {
            font2 = ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090013);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.red.ut.RedPacketUtils", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            font2 = Typeface.DEFAULT;
        }
        LIZJ = font2;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "red-packet_dot_show", 0);
        LIZLLL = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "red-packet_cover_selected" + C568800MCl.LIZLLL(), 0);
    }

    public static int LJ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static String LIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static void LJFF(DuxTextView duxTextView) {
        if (duxTextView != null) {
            duxTextView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            duxTextView.getPaint().setStrokeWidth(0.5f);
        }
    }

    @JvmStatic
    public static final String LJII(String str) {
        LIZ.getClass();
        if (str != null && str.length() != 0) {
            if (new File(str).exists() || BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
                if (C1900090zR6.LJIILL(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }
                return str;
            }
            return null;
        }
        return null;
    }

    public static RedPacketSpecialCoverConfig LJIIJ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        IMRedPacketCommonConfig.LIZ.getClass();
        List<RedPacketSpecialCoverConfig> specialConfig = IMRedPacketCommonConfig.LIZ().getSpecialConfig();
        if (specialConfig == null || !(true ^ specialConfig.isEmpty())) {
            return null;
        }
        Iterator<T> it = specialConfig.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((RedPacketSpecialCoverConfig) next).getResourceId(), str)) {
                obj = next;
                break;
            }
        }
        return (RedPacketSpecialCoverConfig) obj;
    }

    public static boolean LJIILIIL(String str) {
        String resourceId;
        boolean zLJIILL = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        RedPacketSpecialCoverConfig redPacketSpecialCoverConfigLJIIJ = LJIIJ(str);
        if (redPacketSpecialCoverConfigLJIIJ != null) {
            resourceId = redPacketSpecialCoverConfigLJIIJ.getResourceId();
        } else {
            resourceId = null;
        }
        if (resourceId != null && resourceId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(resourceId);
            sb.append("/data.json");
            try {
                String str2 = C2185541AYr.LIZIZ() + StringBuilderCache.release(sb);
                if (str2.length() != 0) {
                    zLJIILL = C0HQ8.LJIILL(str2);
                    return zLJIILL;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red6", "chres2exi2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zLJIILL;
    }

    public static String LIZJ(Long l) throws Resources.NotFoundException {
        Double dValueOf;
        Long lValueOf;
        if (l != null && (dValueOf = Double.valueOf(l.longValue() / 100)) != null && (lValueOf = Long.valueOf(MathKt__MathJVMKt.roundToLong(dValueOf.doubleValue() * 100))) != null && lValueOf.longValue() > 0) {
            NumberFormat numberFormat = NumberFormat.getInstance();
            numberFormat.setGroupingUsed(false);
            numberFormat.setMaximumFractionDigits(2);
            String str = numberFormat.format(lValueOf.longValue() / 100);
            Intrinsics.checkNotNull(str);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".00");
                return StringBuilderCache.release(sb);
            }
            String strSubstring = str.substring(iIndexOf$default + 1, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() >= 2) {
                return str;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('0');
            return StringBuilderCache.release(sb2);
        }
        String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11475f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJI(Long l) {
        if (l != null) {
            l.longValue();
            long jLongValue = l.longValue() * 1000;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            if (DateUtils.isSameDay(jLongValue)) {
                String str = String.format("%s:%s", Arrays.copyOf(new Object[]{LIZ(calendar.get(11)), LIZ(calendar.get(12))}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            String str2 = String.format("%d-%d %s:%s", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), LIZ(calendar.get(11)), LIZ(calendar.get(12))}, 4));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        return "";
    }

    public static void LIZLLL(final float f, View view) {
        if (view == null) {
            return;
        }
        view.setClipToOutline(true);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JB
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (view2 != null && outline != null) {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            }
        });
    }

    public static void LJIIIZ(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketUtils-getUidBySecUid";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS888S0100000_4(callback, 244));
    }

    public static void LJIILJJIL(FragmentActivity context, CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToast.showText(context, charSequence, 17, 0, 0, -1, i);
    }

    public static IMMember LJIIIIZZ(String str, final String str2, final Function1 function1) {
        Object obj = null;
        if (str != null && str2 != null && str2.length() != 0) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            List listLJIIL = GroupMemberManager.LJIIL(str, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils$getIMMemberBySecUid$memberList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    List<? extends IMMember> list2 = list;
                    Function1<IMMember, Unit> function12 = function1;
                    if (function12 != null) {
                        IMMember iMMember = null;
                        if (list2 != null) {
                            String str3 = str2;
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (Intrinsics.areEqual(((IMContact) next).getSecUid(), str3)) {
                                    iMMember = next;
                                    break;
                                }
                            }
                        }
                        function12.invoke(iMMember);
                    }
                    return Unit.INSTANCE;
                }
            });
            if (listLJIIL == null) {
                return null;
            }
            Iterator it = listLJIIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((IMContact) next).getSecUid(), str2)) {
                    obj = next;
                    break;
                }
            }
            return (IMMember) obj;
        }
        function1.invoke(null);
        return null;
    }

    public static boolean LJIIJJI(RedPacketUtils redPacketUtils, String str, Integer num, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        redPacketUtils.getClass();
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (num != null && num.intValue() == 5) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0191  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Triple<java.lang.Boolean, com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams, java.lang.String> LIZIZ(final android.content.Context r13, final java.lang.String r14, final java.lang.String r15, final java.lang.String r16, final java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils.LIZIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):kotlin.Triple");
    }

    public static void LJIILLIIL(FragmentActivity ctx, int i, String str, String url, final C14VC callback, boolean z) {
        boolean z2;
        int i2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizCode=");
        sb.append(i);
        sb.append(", bizMsg=");
        sb.append(str);
        sb.append(", authUrl=");
        if (url != null && url.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(!z2);
        C0MRZ.LIZJ("RedPacketUtils", StringBuilderCache.release(sb));
        if (i == RedPacketBusinessCode.NEED_REAL_NAME_VERIFY.getValue()) {
            callback.LJFF(str, true, false, false);
            return;
        }
        if (i == RedPacketBusinessCode.SEND_NEED_CONFIRM.getValue()) {
            callback.LJFF(str, true, false, false);
            return;
        }
        if (i != RedPacketBusinessCode.FORBIDDEN.getValue() && i != RedPacketBusinessCode.PUNISH_FORBIDDEN.getValue() && i != RedPacketBusinessCode.SEND_FORBIDDEN_LOCK.getValue() && i != RedPacketBusinessCode.FAIL_CJ.getValue() && i != RedPacketBusinessCode.DEFAULT_FAIL.getValue()) {
            RedPacketBusinessCode redPacketBusinessCode = RedPacketBusinessCode.VERIFICATION_CODE;
            if (i != redPacketBusinessCode.getValue() && i != RedPacketBusinessCode.SLIDER_CODE.getValue()) {
                if (i == RedPacketBusinessCode.OPEN_AUTH_VERIFY.getValue()) {
                    if (url != null && url.length() != 0) {
                        LJ = new WeakReference<>(callback);
                        if (z) {
                            C1AZ2.LIZIZ(ctx, url, "");
                        } else {
                            final ALambdaS925S0100000_41 aLambdaS925S0100000_41 = new ALambdaS925S0100000_41(callback, 36);
                            Intrinsics.checkNotNullParameter(url, "url");
                            if (!StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://cjpay", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "https", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://webcast_lynxview", false, 2, null)) {
                                C1726060uuP.LIZJ(url, "redpacket_real_name", "smart_router");
                            } else {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("schema", url);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red7", "opsc", "org/json/JSONException", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("schema: ");
                                    sb2.append(url);
                                    C0MRZ.LIZIZ("RedPacketPaymentUtils", StringBuilderCache.release(sb2));
                                    C559630LqQ.LJI(e, false, false, 14);
                                }
                                TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                                companion.setContext(ctx);
                                companion.setRiskInfoParams(C1AZ2.LIZ());
                                companion.pay(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 98, "", "", null, new IH5PayCallback() { // from class: X.0IUI
                                    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                                    public final void onResult(int i3, String str2) {
                                        Function1<String, Unit> function1 = aLambdaS925S0100000_41;
                                        if (function1 != null) {
                                            function1.invoke(str2);
                                        }
                                    }
                                });
                            }
                        }
                        callback.LJI();
                        return;
                    }
                    C0MRZ.LIZIZ("RedPacketUtils", "verifyByBizCode AUTH_VERIFY but authUrl invalid");
                    callback.LJFF(C23435090c.LIZ(R.string.__res_0x7f1147bb), true, false, false);
                    return;
                }
                if (i == RedPacketBusinessCode.GAMBLING_FAIL.getValue()) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(ctx);
                    String string = ctx.getResources().getString(R.string.__res_0x7f114031);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    builder.setTitle(string);
                    builder.setMessage(str);
                    builder.setPositiveButton(ctx.getResources().getString(R.string.__res_0x7f114030), (DialogInterface.OnClickListener) null);
                    builder.create().showDmtDialog();
                    return;
                }
                if (i == RedPacketBusinessCode.CREATE_LIMIT.getValue()) {
                    if (str == null || str.length() == 0) {
                        return;
                    }
                    Intrinsics.checkNotNull(str);
                    DuxToast.showText(ctx, str);
                    return;
                }
                callback.LJFF(str, true, false, false);
                return;
            }
            if (i == redPacketBusinessCode.getValue()) {
                i2 = 3059;
            } else {
                i2 = 3058;
            }
            C1754270vdu.LIZ().getProxy().popCaptcha(ctx, i2, new InterfaceC2247151Cqc() { // from class: X.1AYs
                @Override // X.InterfaceC2247151Cqc
                public final void onClose() {
                    C0MRZ.LIZJ("RedPacketUtils", "popCaptcha onClose");
                }

                @Override // X.InterfaceC2247151Cqc
                public final void onResult(boolean z3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("popCaptcha onResult: ");
                    sb3.append(z3);
                    C0MRZ.LIZJ("RedPacketUtils", StringBuilderCache.release(sb3));
                    callback.LJFF(null, false, false, false);
                }
            });
            return;
        }
        callback.LJFF(str, true, false, false);
    }
}
