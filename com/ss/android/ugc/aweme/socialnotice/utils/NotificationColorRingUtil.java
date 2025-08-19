package com.ss.android.ugc.aweme.socialnotice.utils;

import X.C1853130yDM;
import X.C1853190yDS;
import X.C1853500yDx;
import X.C379470EnW;
import X.C381700Er7;
import X.C387380F0r;
import X.InterfaceC1853100yDJ;
import X.InterfaceC371120Ea3;
import Y.AConsumerS135S0100000_48;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class NotificationColorRingUtil {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(709));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(710));
    public static final int LJ;
    public static final int LJFF;
    public static final Set<String> LJI;
    public static boolean LJII;

    static {
        float f = 13;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJI = new LinkedHashSet();
    }

    @JvmStatic
    public static final void LIZJ(ViewGroup viewGroup) {
        Integer numValueOf;
        if (viewGroup != null) {
            ViewExtensionFunctionsKt.setMarginCompat(viewGroup, LJ, ((Number) LIZJ.getValue()).intValue(), -1, -1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onColorRingHide, avatarHashCode = ");
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i("NotificationColorRingUtil", StringBuilderCache.release(sb));
    }

    public static void LJFF(List list, ViewGroup viewGroup) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (viewGroup.indexOfChild(view) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC1853100yDJ interfaceC1853100yDJ, User user) {
        boolean z;
        String uid;
        if (C1853500yDx.LIZIZ.LJIIIIZZ()) {
            if (user != null && !user.isBlock && !user.isBlocked() && user.userNotSee != 1) {
                z = true;
            } else {
                z = false;
                ALog.i("NotificationColorRingUtil", "fail to show color ring as user not valid");
            }
            if (interfaceC1853100yDJ != null) {
                if (z) {
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                } else {
                    uid = "";
                }
                interfaceC1853100yDJ.LIZIZ(new C1853190yDS(true, uid), null);
            }
        }
    }

    @JvmStatic
    public static final void LJ(ViewGroup viewGroup, InterfaceC1853100yDJ interfaceC1853100yDJ) {
        Integer numValueOf;
        if (C1853500yDx.LIZIZ.LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreViewState, avatarHashCode = ");
            if (viewGroup != null) {
                numValueOf = Integer.valueOf(viewGroup.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.i("NotificationColorRingUtil", StringBuilderCache.release(sb));
            if (interfaceC1853100yDJ != null) {
                interfaceC1853100yDJ.LIZIZ(new C1853190yDS("", 1), null);
            }
        }
        if (viewGroup != null) {
            ViewExtensionFunctionsKt.setMarginCompat(viewGroup, LJ, ((Number) LIZJ.getValue()).intValue(), -1, -1);
        }
    }

    @JvmStatic
    public static final void LIZLLL(ViewGroup viewGroup, C1853130yDM info, Long l) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onColorRingShow, avatarHashCode = ");
        if (viewGroup != null) {
            numValueOf = Integer.valueOf(viewGroup.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i("NotificationColorRingUtil", StringBuilderCache.release(sb));
        if (viewGroup != null) {
            ViewExtensionFunctionsKt.setMarginCompat(viewGroup, LJFF, ((Number) LIZLLL.getValue()).intValue(), -1, -1);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(l);
        sb2.append('_');
        C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
        String str = info.LIZ;
        if (str == null) {
            str = "";
        }
        sb2.append(c1853500yDx.LIZ(str));
        String strRelease = StringBuilderCache.release(sb2);
        Set<String> set = LJI;
        if (!set.contains(strRelease)) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : set) {
                String str3 = str2;
                if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) String.valueOf(l), false, 2, (Object) null)) {
                    arrayList.add(str2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LJI.remove(it.next());
            }
            LJI.add(strRelease);
            C381700Er7.LIZIZ.LIZJ(ApiTable.BasicUser, C379470EnW.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(info.LIZ))).LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS892S0100000_8(AFLambdaS387S0000000_29.get$arr$(194), (Function1<? super InterfaceC371120Ea3, C387380F0r>) 359), 96), new AConsumerS135S0100000_48((Function1) AFLambdaS365S0000000_12.get$arr$(811), 96));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r10, android.view.View r11, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify r12, final android.view.View r13, androidx.fragment.app.Fragment r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, android.view.View, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View, androidx.fragment.app.Fragment):void");
    }
}
