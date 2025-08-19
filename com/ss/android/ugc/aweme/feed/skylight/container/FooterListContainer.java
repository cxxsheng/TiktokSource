package com.ss.android.ugc.aweme.feed.skylight.container;

import X.AnonymousClass1437;
import X.C1179304ce;
import X.C141R;
import X.C141S;
import X.C141Y;
import X.C142A;
import X.C202386140v;
import X.C2255108lm;
import X.C709902j8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.feed.widget.AvatarListOverlapView;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FooterListContainer {
    public static final /* synthetic */ int LJIIJ = 0;
    public final ViewGroup LIZ;
    public final C202386140v LIZIZ;
    public AnonymousClass1437 LIZJ;
    public C141Y LIZLLL;
    public final FollowSkyLightUnreadBiz LJ;
    public View LJFF;
    public final ViewGroup LJI;
    public final AvatarListOverlapView LJII;
    public final TextView LJIIIIZZ;
    public final DmtGradientDrawableTextView LJIIIZ;

    public final void LIZJ() {
        AnonymousClass1437 anonymousClass1437 = this.LIZJ;
        int size = 0;
        if (anonymousClass1437 != null && !anonymousClass1437.getUserVisibleHint()) {
            return;
        }
        C142A c142aLIZIZ = LIZIZ();
        int i = c142aLIZIZ.LIZ;
        int i2 = c142aLIZIZ.LIZIZ;
        String str = c142aLIZIZ.LIZJ;
        long j = c142aLIZIZ.LIZLLL;
        String str2 = c142aLIZIZ.LJ;
        Boolean bool = c142aLIZIZ.LJFF;
        boolean z = c142aLIZIZ.LJI;
        String str3 = c142aLIZIZ.LJII;
        String str4 = c142aLIZIZ.LJIIIIZZ;
        Map<String, Object> map = c142aLIZIZ.LJIIJ;
        Context context = this.LIZ.getContext();
        if (context instanceof FragmentActivity) {
            size = C2255108lm.LIZ((FragmentActivity) context).o.size();
        }
        SkyLightLogger.LIZJ(i, i2, str, j, str2, bool, z, str3, str4, map, size, c142aLIZIZ.LJIIIZ);
    }

    public final C142A LIZIZ() {
        boolean z;
        long jLJJLL;
        SkylightUnreadResp skylightUnreadResp;
        List<User> userList;
        String uid;
        SkylightUnreadResp skylightUnreadResp2;
        List<User> userList2;
        User user;
        SkylightUnreadResp skylightUnreadResp3;
        SkylightUnreadResp skylightUnreadResp4;
        List<User> userList3;
        C142A c142a = new C142A();
        String value = SkyLightLogger.ModuleName.RECENT_UPDATE.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        c142a.LJ = value;
        C141Y c141y = this.LIZLLL;
        if (c141y != null && (skylightUnreadResp4 = c141y.LIZJ) != null && (userList3 = skylightUnreadResp4.getUserList()) != null && userList3.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        c142a.LJFF = Boolean.valueOf(!z);
        Map<String, Object> map = c142a.LJIIJ;
        C141Y c141y2 = this.LIZLLL;
        if (c141y2 != null && (skylightUnreadResp3 = c141y2.LIZJ) != null) {
            jLJJLL = skylightUnreadResp3.LJJLL();
        } else {
            jLJJLL = 0;
        }
        map.put("user_cnt", Long.valueOf(jLJJLL));
        C141Y c141y3 = this.LIZLLL;
        if (c141y3 != null && (skylightUnreadResp = c141y3.LIZJ) != null && (userList = skylightUnreadResp.getUserList()) != null && userList.size() == 1) {
            C141Y c141y4 = this.LIZLLL;
            if (c141y4 != null && (skylightUnreadResp2 = c141y4.LIZJ) != null && (userList2 = skylightUnreadResp2.getUserList()) != null && (user = userList2.get(0)) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            c142a.LIZJ = uid;
            c142a.LJIIIIZZ = SkyLightLogger.NoticeType.UNREAD.getValue();
        }
        return c142a;
    }

    public final void LIZLLL(List<? extends C141Y> list, boolean z) {
        Object obj;
        Object next;
        C141Y c141y;
        Object obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((C141Y) next).LIZIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C141Y c141y2 = (C141Y) next;
        if (z && (c141y = this.LIZLLL) != null) {
            int i = c141y.LIZ;
            if (i != 1) {
                if (i != 12) {
                    if (i != 15) {
                        obj2 = null;
                    } else {
                        obj2 = c141y.LIZLLL;
                    }
                } else {
                    obj2 = c141y.LIZJ;
                }
            } else {
                obj2 = c141y.LIZIZ;
            }
            if (c141y2 != null) {
                int i2 = c141y2.LIZ;
                if (i2 != 1) {
                    if (i2 != 12) {
                        if (i2 == 15) {
                            obj = c141y2.LIZLLL;
                        }
                    } else {
                        obj = c141y2.LIZJ;
                    }
                } else {
                    obj = c141y2.LIZIZ;
                }
            }
            if (C709902j8.LIZ(obj2, obj)) {
                return;
            }
        }
        this.LIZLLL = c141y2;
        LIZ(c141y2, true);
        if (this.LIZLLL != null) {
            LIZJ();
        }
    }

    public FooterListContainer(ViewGroup rootView, C202386140v skyLightViewModel) {
        C141R c141r;
        FollowSkyLightUnreadBiz followSkyLightUnreadBiz;
        ViewGroup viewGroup;
        AvatarListOverlapView avatarListOverlapView;
        TextView textView;
        MutableLiveData<Boolean> mutableLiveData;
        View viewInflate;
        List<C141R<Object>> listLIZ;
        Object next;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(skyLightViewModel, "skyLightViewModel");
        this.LIZ = rootView;
        this.LIZIZ = skyLightViewModel;
        C141S c141s = skyLightViewModel.p;
        if (c141s != null && (listLIZ = c141s.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof FollowSkyLightUnreadBiz) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c141r = (C141R) next;
        } else {
            c141r = null;
        }
        if (c141r instanceof FollowSkyLightUnreadBiz) {
            followSkyLightUnreadBiz = (FollowSkyLightUnreadBiz) c141r;
        } else {
            followSkyLightUnreadBiz = null;
        }
        this.LJ = followSkyLightUnreadBiz;
        if (this.LJFF == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.guv);
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.LJFF = viewInflate;
        }
        View view = this.LJFF;
        Intrinsics.checkNotNull(view);
        this.LJFF = view;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf3);
        } else {
            viewGroup = null;
        }
        this.LJI = viewGroup;
        if (viewGroup != null) {
            avatarListOverlapView = (AvatarListOverlapView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bac);
        } else {
            avatarListOverlapView = null;
        }
        this.LJII = avatarListOverlapView;
        if (avatarListOverlapView != null) {
            avatarListOverlapView.setMaxAvatarNumber(2);
            avatarListOverlapView.setAvatarBorderSize(2.0f);
            avatarListOverlapView.setAvatarOffset(14.0f);
            avatarListOverlapView.setAvatarSize(24.0f);
        }
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2s1_res_0x7f0abb09);
        } else {
            textView = null;
        }
        this.LJIIIIZZ = textView;
        this.LJIIIZ = viewGroup != null ? (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._266_res_0x7f0abd43) : null;
        LifecycleOwner lifecycleOwner = this.LIZIZ.q;
        if (lifecycleOwner != null && followSkyLightUnreadBiz != null && (mutableLiveData = followSkyLightUnreadBiz.LJFF) != null) {
            mutableLiveData.observe(lifecycleOwner, new C1179304ce(new ALambdaS924S0100000_40(this, 128)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C141Y r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.container.FooterListContainer.LIZ(X.141Y, boolean):void");
    }
}
