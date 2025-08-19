package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C0O4K;
import X.C1672530tW4;
import X.C1D09;
import X.C1DZD;
import X.C1DZX;
import X.C21629519e6;
import X.C2262231DZq;
import X.C2262761Dah;
import X.C2262931Day;
import X.C435401fx;
import X.C815490Vs8;
import X.InterfaceC19307810Yv;
import X.InterfaceC2262811Dam;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class PostPrivateChangeComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection g;
    public boolean e;
    public final Map<String, C1672530tW4> f = new HashMap();

    static {
        ArrayList arrayList = new ArrayList(4);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_VISIBLE_CHANGE, false, "onVisibleChange"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostPrivateChangeComponent";
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        C1DZD c1dzdPy;
        PostAwemeAdapter awemeAdapter;
        boolean z;
        Fragment fragment;
        C1DZD c1dzdPy2;
        C2262931Day c2262931DayTK0;
        C2262761Dah c2262761Dah;
        C1DZD c1dzdPy3;
        AbsPostAwemeModel absPostAwemeModelOT;
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        Boolean boolIsMyProfile = null;
        if (interfaceC19307810Yv != null) {
            c1dzdPy = interfaceC19307810Yv.py();
            if (c1dzdPy != null) {
                awemeAdapter = c1dzdPy.getAwemeAdapter();
            }
            if (privateModelEvent.LIZIZ == null && awemeAdapter != null) {
                if (c1dzdPy != null) {
                    boolIsMyProfile = c1dzdPy.isMyProfile();
                }
                int size = 0;
                if (Intrinsics.areEqual(boolIsMyProfile, Boolean.TRUE) && C815490Vs8.LIZIZ()) {
                    this.e = true;
                    InterfaceC19307810Yv interfaceC19307810Yv2 = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                    if (interfaceC19307810Yv2 != null && (c1dzdPy3 = interfaceC19307810Yv2.py()) != null && (absPostAwemeModelOT = c1dzdPy3.oT()) != null) {
                        Aweme aweme = privateModelEvent.LIZIZ;
                        aweme.getStatus();
                        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                        boolean zLIZ = privacyPermissionService.LIZ(aweme);
                        C1D09.LIZIZ.LIZ().LJII();
                        if (!C435401fx.LIZ() || !privateModelEvent.LJI ? !(privateModelEvent.LJFF != 1 || zLIZ) : !(zLIZ || C21629519e6.LJJJZ(aweme))) {
                            absPostAwemeModelOT.LJJIIZI(aweme, false);
                        } else if (!TextUtils.isEmpty(aweme.getStoryWrappedAwemeId()) && privateModelEvent.LJFF != 1 && privacyPermissionService.LIZ(aweme)) {
                            ((HashMap) this.f).put(aweme.getAid(), privateModelEvent);
                        }
                        LJIIIZ(absPostAwemeModelOT, c1dzdPy3);
                    }
                    if (c1dzdPy != null && (c2262931DayTK0 = c1dzdPy.TK0()) != null && (c2262761Dah = c2262931DayTK0.LIZJ) != null && c2262761Dah.LIZLLL) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ProfileTabLongPressPanelExp.LIZ() && (fragment = this.b) != null && fragment.isResumed() && z) {
                        this.e = false;
                        InterfaceC19307810Yv interfaceC19307810Yv3 = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                        if (interfaceC19307810Yv3 != null && (c1dzdPy2 = interfaceC19307810Yv3.py()) != null) {
                            AbsPostAwemeModel absPostAwemeModelOT2 = c1dzdPy2.oT();
                            PostAwemeAdapter awemeAdapter2 = c1dzdPy2.getAwemeAdapter();
                            InterfaceC2262811Dam interfaceC2262811DamQK0 = c1dzdPy2.QK0();
                            String userId = c1dzdPy2.getUserId();
                            if (absPostAwemeModelOT2 != null) {
                                List items = absPostAwemeModelOT2.getItems();
                                if (items != null) {
                                    size = items.size();
                                }
                                ArrayList arrayList = new ArrayList();
                                for (int i = size - 1; -1 < i; i--) {
                                    Intrinsics.checkNotNull(items);
                                    Aweme aweme2 = (Aweme) items.get(i);
                                    if (!aweme2.isTop() && PrivacyPermissionService.LIZIZ.LIZ(aweme2)) {
                                        if (interfaceC2262811DamQK0 != null) {
                                            interfaceC2262811DamQK0.lh1(aweme2);
                                        }
                                        Intrinsics.checkNotNull(aweme2);
                                        arrayList.add(aweme2);
                                    }
                                }
                                for (C1672530tW4 c1672530tW4 : ((HashMap) this.f).values()) {
                                    absPostAwemeModelOT2.LJIJJ(c1672530tW4.LIZIZ, c1672530tW4.LIZLLL, c1672530tW4.LIZJ);
                                }
                                ((HashMap) this.f).clear();
                                absPostAwemeModelOT2.LJIIZILJ(userId, arrayList);
                                if (awemeAdapter2 != null) {
                                    awemeAdapter2.notifyDataSetChanged();
                                }
                                LJIIIZ(absPostAwemeModelOT2, c1dzdPy2);
                            }
                        }
                        C1DZX c1dzx = (C1DZX) LIZJ(C1DZX.class);
                        if (c1dzx != null) {
                            c1dzx.ME0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                List<T> list = awemeAdapter.mItems;
                if (list != 0) {
                    int size2 = list.size();
                    while (size < size2) {
                        Aweme aweme3 = (Aweme) list.get(size);
                        if (Intrinsics.areEqual(aweme3.getAid(), privateModelEvent.LIZIZ.getAid())) {
                            aweme3.setStatus(privateModelEvent.LIZIZ.getStatus());
                            awemeAdapter.notifyItemChanged(size);
                            return;
                        }
                        size++;
                    }
                    return;
                }
                return;
            }
        }
        c1dzdPy = null;
        awemeAdapter = null;
        if (privateModelEvent.LIZIZ == null) {
        }
    }

    public static void LJIIIZ(AbsPostAwemeModel absPostAwemeModel, C1DZD c1dzd) {
        User user;
        if (absPostAwemeModel.getData() != null && absPostAwemeModel.getData().size() < 10 && !absPostAwemeModel.isHasMore() && c1dzd != null && (user = c1dzd.getUser()) != null) {
            user.setAwemeCount(absPostAwemeModel.getData().size());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C2262231DZq c2262231DZq;
        C1DZD c1dzdPy;
        C1DZD c1dzdPy2;
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 102) {
            EventBus.getDefault().unregister(this);
            return;
        }
        int size = 0;
        if (i == 103) {
            if (this.e) {
                this.e = false;
                InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                if (interfaceC19307810Yv != null && (c1dzdPy2 = interfaceC19307810Yv.py()) != null) {
                    AbsPostAwemeModel absPostAwemeModelOT = c1dzdPy2.oT();
                    PostAwemeAdapter awemeAdapter = c1dzdPy2.getAwemeAdapter();
                    InterfaceC2262811Dam interfaceC2262811DamQK0 = c1dzdPy2.QK0();
                    String userId = c1dzdPy2.getUserId();
                    if (absPostAwemeModelOT != null) {
                        List items = absPostAwemeModelOT.getItems();
                        if (items != null) {
                            size = items.size();
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = size - 1; -1 < i2; i2--) {
                            Intrinsics.checkNotNull(items);
                            Aweme aweme = (Aweme) items.get(i2);
                            if (!aweme.isTop() && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                                if (interfaceC2262811DamQK0 != null) {
                                    interfaceC2262811DamQK0.lh1(aweme);
                                }
                                Intrinsics.checkNotNull(aweme);
                                arrayList.add(aweme);
                            }
                        }
                        for (C1672530tW4 c1672530tW4 : ((HashMap) this.f).values()) {
                            absPostAwemeModelOT.LJIJJ(c1672530tW4.LIZIZ, c1672530tW4.LIZLLL, c1672530tW4.LIZJ);
                        }
                        ((HashMap) this.f).clear();
                        absPostAwemeModelOT.LJIIZILJ(userId, arrayList);
                        if (awemeAdapter != null) {
                            awemeAdapter.notifyDataSetChanged();
                        }
                        LJIIIZ(absPostAwemeModelOT, c1dzdPy2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 104 && (c039g instanceof C2262231DZq) && (c2262231DZq = (C2262231DZq) c039g) != null) {
            boolean z2 = c2262231DZq.LIZIZ;
            if (ProfileTabLongPressPanelExp.LIZ() && z2 && this.e) {
                this.e = false;
                InterfaceC19307810Yv interfaceC19307810Yv2 = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                if (interfaceC19307810Yv2 != null && (c1dzdPy = interfaceC19307810Yv2.py()) != null) {
                    AbsPostAwemeModel absPostAwemeModelOT2 = c1dzdPy.oT();
                    PostAwemeAdapter awemeAdapter2 = c1dzdPy.getAwemeAdapter();
                    InterfaceC2262811Dam interfaceC2262811DamQK02 = c1dzdPy.QK0();
                    String userId2 = c1dzdPy.getUserId();
                    if (absPostAwemeModelOT2 != null) {
                        List items2 = absPostAwemeModelOT2.getItems();
                        if (items2 != null) {
                            size = items2.size();
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = size - 1; -1 < i3; i3--) {
                            Intrinsics.checkNotNull(items2);
                            Aweme aweme2 = (Aweme) items2.get(i3);
                            if (!aweme2.isTop() && PrivacyPermissionService.LIZIZ.LIZ(aweme2)) {
                                if (interfaceC2262811DamQK02 != null) {
                                    interfaceC2262811DamQK02.lh1(aweme2);
                                }
                                Intrinsics.checkNotNull(aweme2);
                                arrayList2.add(aweme2);
                            }
                        }
                        for (C1672530tW4 c1672530tW42 : ((HashMap) this.f).values()) {
                            absPostAwemeModelOT2.LJIJJ(c1672530tW42.LIZIZ, c1672530tW42.LIZLLL, c1672530tW42.LIZJ);
                        }
                        ((HashMap) this.f).clear();
                        absPostAwemeModelOT2.LJIIZILJ(userId2, arrayList2);
                        if (awemeAdapter2 != null) {
                            awemeAdapter2.notifyDataSetChanged();
                        }
                        LJIIIZ(absPostAwemeModelOT2, c1dzdPy);
                    }
                }
            }
        }
    }
}
