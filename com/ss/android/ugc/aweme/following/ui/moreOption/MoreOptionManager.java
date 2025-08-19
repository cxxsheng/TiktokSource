package com.ss.android.ugc.aweme.following.ui.moreOption;

import X.AbstractC19457410xd;
import X.AbstractViewOnClickListenerC19455010xF;
import X.C19455710xM;
import X.C19457210xb;
import X.C19457310xc;
import X.C19460310y6;
import X.C2245708kG;
import android.content.Context;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes33.dex */
public final class MoreOptionManager {
    public static boolean LIZLLL;
    public final C19457210xb LIZ;
    public final MoreOptionDialog LIZIZ;
    public User LIZJ;

    public static final class Companion {
        public static Function1 LIZIZ() {
            return AFLambdaS396S0000000_38.get$arr$(204);
        }

        public static Function1 LIZJ() {
            return AFLambdaS396S0000000_38.get$arr$(205);
        }

        public static Function1 LIZLLL() {
            return AFLambdaS396S0000000_38.get$arr$(206);
        }

        public static MoreOptionManager LIZ(FragmentActivity activity, LifecycleOwner parent, String eventType, String enterMethod, String previousPage, Function1 getListItems) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            Intrinsics.checkNotNullParameter(getListItems, "getListItems");
            return new MoreOptionManager(new C19457210xb(activity, parent, eventType, new C19457310xc(AFLambdaS365S0000000_12.get$arr$(278), getListItems), enterMethod, previousPage, null, 64));
        }
    }

    public MoreOptionManager(C19457210xb param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        MoreOptionDialog moreOptionDialog = new MoreOptionDialog();
        this.LIZIZ = moreOptionDialog;
        moreOptionDialog.setOnDismissListener(AFLambdaS326S0000000_28.get$arr$(341));
    }

    public final void LIZ(User user, View view, FragmentManager fragmentManager, String enterMethod, int i, boolean z) {
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZJ = user;
        Map<Integer, String> map = C19460310y6.LIZ;
        C19457210xb c19457210xb = this.LIZ;
        String str = c19457210xb.LIZJ;
        String enterMethod2 = c19457210xb.LJ;
        String secondPage = c19457210xb.LJI;
        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("relation_tag", C2245708kG.LIZ(Integer.valueOf(user.getFollowStatus())));
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("second_page", secondPage);
        if (!TextUtils.isEmpty(enterMethod2)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_more_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowingMoreShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;)V", "0");
        AbstractC19457410xd abstractC19457410xd = this.LIZ.LIZLLL;
        if (abstractC19457410xd.LIZ == MoreOptionPopType.DIALOG) {
            Intrinsics.checkNotNull(abstractC19457410xd, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.moreOption.BottomDialogOption");
            C19457310xc c19457310xc = (C19457310xc) abstractC19457410xd;
            if (this.LIZIZ.isAdded()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                CrashlyticsWrapper.log("FRMoreOptionManageractivity state saved");
                return;
            }
            User user2 = null;
            if (view != null) {
                IBinder windowToken = view.getWindowToken();
                Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                Object systemService = this.LIZ.LIZ.getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                }
            }
            ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 332);
            C19457210xb c19457210xb2 = this.LIZ;
            Context context = c19457210xb2.LIZ;
            MoreOptionDialog moreOptionDialog = this.LIZIZ;
            String str2 = c19457210xb2.LIZJ;
            User user3 = this.LIZJ;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUser");
            } else {
                user2 = user3;
            }
            C19455710xM c19455710xM = new C19455710xM(context, moreOptionDialog, str2, user2, aLambdaS869S0100000_38, enterMethod, i, this.LIZ.LJFF);
            List<Class<? extends AbstractViewOnClickListenerC19455010xF>> listInvoke = c19457310xc.LIZJ.invoke(user);
            List<Class<? extends AbstractViewOnClickListenerC19455010xF>> listInvoke2 = c19457310xc.LIZIZ.invoke(user);
            if (z && TypeIntrinsics.isMutableIterator(listInvoke.iterator())) {
                Iterator<Class<? extends AbstractViewOnClickListenerC19455010xF>> it = listInvoke.iterator();
                Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<java.lang.Class<out com.ss.android.ugc.aweme.following.ui.moreOption.option.AbstractOptionItem>>");
                Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
                while (itAsMutableIterator.hasNext()) {
                    if (Intrinsics.areEqual(itAsMutableIterator.next(), TopSwitchOption.class)) {
                        itAsMutableIterator.remove();
                    }
                }
            }
            this.LIZIZ.setParam(c19455710xM, listInvoke2, listInvoke);
            LIZLLL = true;
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("MoreOptionBottomSheetDialogFragment");
                if (fragmentFindFragmentByTag != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                }
                fragmentTransactionBeginTransaction.remove(this.LIZIZ);
                this.LIZIZ.show(fragmentTransactionBeginTransaction, "MoreOptionBottomSheetDialogFragment");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.mor4.mor5", "smoropt2di", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "FRMoreOptionManager crash happened cause by the MoreOptionFragment show");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FRMoreOptionManager");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            }
        }
    }
}
