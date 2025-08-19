package com.ss.android.ugc.aweme.comment.util;

import X.AbstractC21647719h2;
import X.C1068910doU;
import X.C241000ph;
import X.C565630M0g;
import X.InterfaceC1040120d43;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class CommentHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(213));

    @JvmStatic
    public static final boolean LJI(Comment comment) {
        if (comment != null) {
            if ((comment.getReplyId() == null || Intrinsics.areEqual(comment.getReplyId(), "0")) && comment.getStickPosition() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final CharSequence LIZIZ(long j) {
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(j));
        if (!CommentListQualityOptExp.LIZJ() && LargeFontModeService.LIZ().inFeatureListExperimentGroups() && StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            return StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        return displayCount;
    }

    @JvmStatic
    public static final boolean LJFF(ICommentItem iCommentItem) {
        InterfaceC1040120d43 interfaceC1040120d43;
        Comment comment;
        Comment comment2;
        if (iCommentItem == null || !(iCommentItem instanceof InterfaceC1040120d43) || (((comment = (interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem).getComment()) != null && comment.getCommentType() == 2) || (comment2 = interfaceC1040120d43.getComment()) == null || comment2.getStickPosition() != 1)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZ(Integer num) throws Resources.NotFoundException {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (num != null) {
            if (num.intValue() == 1) {
                String string = applicationContext.getResources().getString(R.string.__res_0x7f110a33);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (num.intValue() == 2) {
                String string2 = applicationContext.getResources().getString(R.string.__res_0x7f110a34);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            if (num.intValue() == 3) {
                String string3 = applicationContext.getResources().getString(R.string.__res_0x7f110a35);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        return C241000ph.LIZ;
    }

    @JvmStatic
    public static final void LJIIIIZZ(View view) {
        if (view != null && (view.getParent() instanceof ConstraintLayout)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            layoutParams2.topToTop = ((View) parent).getId();
            Object parent2 = view.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            layoutParams2.bottomToBottom = ((View) parent2).getId();
            layoutParams2.matchConstraintMaxHeight = UnitUtils.dp2px(66.0d);
            layoutParams2.verticalBias = 0.0f;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = UnitUtils.dp2px(0.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }

    @JvmStatic
    public static final float LIZJ(Context context, boolean z) {
        C1068910doU c1068910doU = C1068910doU.LIZIZ;
        if (c1068910doU.LJFF(context)) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iLIZ = DuxWindowAdaptManager.LJI(null).LIZJ;
            if (z) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                iLIZ = c1068910doU.LIZ(appContextManager.getApplicationContext());
                if (iLIZ <= 0) {
                    iLIZ = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
                }
            }
            return iLIZ;
        }
        return UtilsKt.LIZ(377.0f);
    }

    @JvmStatic
    public static final boolean LJ(FragmentActivity fragmentActivity, String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        AbstractC21647719h2.w.getClass();
        String strTl1 = C565630M0g.LIZ(fragmentActivity).Tl1();
        if (strTl1.length() == 0) {
            return true;
        }
        return Intrinsics.areEqual(strTl1, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJII(java.lang.Integer r4, X.C1046280dDz r5) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB.LIZLLL
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L48
            if (r4 == 0) goto L48
            int r0 = r4.intValue()
            if (r2 != r0) goto L48
            if (r5 == 0) goto L46
            int r0 = r5.LJ
            if (r0 == 0) goto L3b
            java.lang.String r1 = r5.LJIILJJIL
        L16:
            java.lang.String r0 = "comment_fragment_preload"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2f
            X.0drE r0 = com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService r1 = X.C1067430dm6.LIZ
            if (r5 == 0) goto L39
            java.lang.String r0 = r5.LJIILJJIL
        L29:
            boolean r0 = r1.isMoreScene(r0)
            if (r0 == 0) goto L48
        L2f:
            if (r5 != 0) goto L3b
            r0 = r3
        L32:
            boolean r0 = com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper.LJFF(r0, r3)
            if (r0 == 0) goto L48
            return r2
        L39:
            r0 = r3
            goto L29
        L3b:
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r5.LIZ
            java.lang.String r0 = r5.LIZIZ
            java.lang.String r0 = X.C1052020dNF.LJ(r1, r0)
            java.lang.String r3 = r5.LIZJ
            goto L32
        L46:
            r1 = r3
            goto L16
        L48:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.util.CommentHelper.LJII(java.lang.Integer, X.0dDz):boolean");
    }

    @JvmStatic
    public static final String LIZLLL(Context context, String str, List<? extends TextExtraStruct> list) {
        int end;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            int iLIZJ = EmojiViewHelper.LIZJ(context, str);
            if (iLIZJ != 0 && (iLIZJ == 1 || iLIZJ == 2)) {
                arrayList.add("emoji");
            }
            if (list == null) {
                end = 0;
            } else {
                end = 0;
                for (TextExtraStruct textExtraStruct : list) {
                    end += textExtraStruct.getEnd() - textExtraStruct.getStart();
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        TextExtraStruct textExtraStruct2 = (TextExtraStruct) it.next();
                        if (textExtraStruct2 != null && textExtraStruct2.getType() == 0 && textExtraStruct2.getSubtype() == 0) {
                            arrayList.add("mention");
                            break;
                        }
                    }
                }
            }
            List listLJIIL = EmojiViewHelper.LJIIL(context, str, null);
            Intrinsics.checkNotNullExpressionValue(listLJIIL, "getValidEmojisStr(...)");
            Iterator it2 = ((ArrayList) listLJIIL).iterator();
            int length = 0;
            while (it2.hasNext()) {
                length += ((String) it2.next()).length();
            }
            int i = end + length;
            int i2 = 0;
            for (int i3 = 0; i3 < str.length(); i3++) {
                if (!CharsKt__CharJVMKt.isWhitespace(str.charAt(i3))) {
                    i2++;
                }
            }
            if (i < i2) {
                arrayList.add("text");
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return "";
    }
}
