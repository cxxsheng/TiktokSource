package com.ss.android.ugc.aweme.following.special;

import X.AbstractViewOnClickListenerC19455010xF;
import X.C08CP;
import X.C1074300dxB;
import X.C1115400f1T;
import X.C19456510xU;
import X.C19457610xf;
import X.C19457710xg;
import X.C19465810yz;
import X.C19465910z0;
import X.C556160Lkp;
import X.InterfaceC1301104wI;
import Y.AConsumerS111S0100000_24;
import Y.AObjectS175S0100000_38;
import Y.ARunnableS360S0100000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateVM;
import com.ss.android.ugc.aweme.following.special.api.SpecialFollowBlockApi;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.SpecialFollowOption;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SpecialFollowSkylightAdapter extends C19457610xf implements InterfaceC1301104wI, Observer<FollowStatus> {
    public final Set<String> F;

    @Override // X.C19457510xe
    public final String LLLLZIL() {
        return "homepage_follow";
    }

    @Override // X.C19457510xe
    public final List<Class<? extends AbstractViewOnClickListenerC19455010xF>> LLLLZLL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        List<Class<? extends AbstractViewOnClickListenerC19455010xF>> listLLLLZLL = super.LLLLZLL(user);
        ((ArrayList) listLLLLZLL).add(0, SpecialFollowOption.class);
        return listLLLLZLL;
    }

    @Override // X.C19457610xf, X.C0XMP
    public final long LJIIJJI(int i) {
        User user;
        List<T> list = this.mItems;
        if (list == 0 || i < 0 || i >= list.size()) {
            return -1L;
        }
        Object obj = list.get(i);
        if ((obj instanceof User) && (user = (User) obj) != null && user.specialFollowStatus == 1) {
            return 1L;
        }
        return 2L;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        List<T> list;
        Iterator it;
        FollowStatus t2 = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        int i = 0;
        if (t2.getFollowStatus() != 0 || (list = this.mItems) == 0 || (it = list.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            if (Intrinsics.areEqual(((User) next).getUid(), t2.getUserId())) {
                it.remove();
                notifyItemRemoved(i);
                return;
            }
            i++;
        }
    }

    @Override // X.InterfaceC1301104wI
    public final void LLILLJJLI(User user) {
        Iterator it;
        Intrinsics.checkNotNullParameter(user, "user");
        List<T> list = this.mItems;
        if (list != 0 && (it = list.iterator()) != null) {
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), user)) {
                    it.remove();
                    notifyItemRemoved(i);
                    Disposable disposableSubscribe = RxExtKt.LIZ(((SpecialFollowBlockApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(SpecialFollowBlockApi.class)).blockUser(user.getUid(), user.getSecUid())).subscribe(new AConsumerS111S0100000_24(AFLambdaS396S0000000_38.get$arr$(203), 46), new AConsumerS111S0100000_24(AFLambdaS383S0000000_25.get$arr$(347), 46));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    FragmentActivity fragmentActivity = this.x;
                    if (fragmentActivity != null) {
                        ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(new C1074300dxB(fragmentActivity, new ALambdaS869S0100000_38(disposableSubscribe, 285)), 11));
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    @Override // X.C19457610xf, X.C0XMP
    public final /* bridge */ /* synthetic */ void LJIJJ(int i, RecyclerView.ViewHolder viewHolder) {
        LJIJJ((C19457710xg) viewHolder, i);
    }

    @Override // X.C19457610xf, X.C19457510xe, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1200, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19465810yz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.z, this);
    }

    @Override // X.C19457610xf
    /* renamed from: LLLLZLLLI */
    public final void LJIJJ(C19457710xg c19457710xg, int i) {
        long jLJIIJJI = LJIIJJI(i);
        if (jLJIIJJI == 1) {
            if (c19457710xg != null) {
                c19457710xg.h2(C1115400f1T.LIZ());
            }
        } else {
            if (jLJIIJJI != 2) {
                return;
            }
            if (C1115400f1T.LIZJ()) {
                if (c19457710xg == null) {
                    return;
                }
                c19457710xg.h2("常看的人");
            } else {
                if (c19457710xg == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("推荐添加为");
                sb.append(C1115400f1T.LIZ());
                c19457710xg.h2(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C19457610xf, X.C19457510xe, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C19465910z0 c19465910z0;
        LLLLZLLIL(i);
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
        User user = (User) obj;
        if ((viewHolder instanceof C19465910z0) && (c19465910z0 = (C19465910z0) viewHolder) != null) {
            Intrinsics.checkNotNullParameter(user, "user");
            c19465910z0.v2(user);
        }
        if (user.specialFollowStatus != 1 && !C1115400f1T.LIZJ()) {
            Set<String> set = this.F;
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            if (set.add(uid)) {
                C19456510xU c19456510xU = C19456510xU.LIZIZ;
                String str2 = this.z;
                String uid2 = user.getUid();
                if (uid2 != null) {
                    str = uid2;
                }
                c19456510xU.LIZ(str2, "special_follow_recommend", null, str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialFollowSkylightAdapter(FragmentActivity activity, UnreadRecentUpdateVM recentUpdateVM, String previousPage, String secondPage) {
        super(activity, recentUpdateVM, previousPage, secondPage);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recentUpdateVM, "recentUpdateVM");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        this.F = new LinkedHashSet();
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(activity, 171)), this);
        iUserService.LJJJI(C08CP.LIZ(new ALambdaS897S0100000_13(activity, 172)), new AObjectS175S0100000_38(this, 49));
    }
}
