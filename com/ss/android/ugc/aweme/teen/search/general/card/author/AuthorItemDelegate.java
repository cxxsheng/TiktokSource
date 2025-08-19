package com.ss.android.ugc.aweme.teen.search.general.card.author;

import X.AbstractC1309930k5E;
import X.C1310450k64;
import X.C2203208dP;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310170k5c;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AuthorItemDelegate extends AbstractC1309930k5E<TeenUserCard> implements InterfaceC1310170k5c {
    public final List<TeenBulletItemContainerView> c;
    public final List<AuthorTeenBulletHelper> d;
    public TeenUserCard e;
    public final List<View> f;
    public final Lazy g;
    public final AObjectS165S0100000_28 h;

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return this.f;
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZLLL() {
        C2203208dP.LIZIZ(this.a, new InterfaceC1067450dm8() { // from class: X.0k6J
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k64 = this.a.b;
                if (c1310450k64 != null) {
                    teenAmeBaseFragment = c1310450k64.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String strOptString;
                JSONObject mobData;
                Intrinsics.checkNotNullParameter(params, "params");
                params.LIZJ("author_card", "show_type", false, "default");
                TeenUserCard teenUserCard = this.a.e;
                if (teenUserCard != null && (mobData = teenUserCard.getMobData()) != null) {
                    strOptString = mobData.optString("search_attach_info");
                } else {
                    strOptString = null;
                }
                params.LIZJ(strOptString, "search_attach_info", false, "default");
            }
        });
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZ() {
        MutableLiveData mutableLiveData;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.g.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.observeForever(this.h);
        }
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZJ() {
        MutableLiveData mutableLiveData;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.g.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.removeObserver(this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorItemDelegate(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 924));
        this.h = new AObjectS165S0100000_28(this, 232);
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        List<User> userList;
        int i2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        TeenUserCard teenUserCard = (TeenUserCard) obj;
        this.e = teenUserCard;
        if (teenUserCard != null && (userList = teenUserCard.getUserList()) != null) {
            int size = userList.size();
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rjd);
            if (size > 3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dmtTextView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(dmtTextView, 4192));
            int iMin = Math.min(3, size);
            int size2 = iMin - ((ArrayList) this.c).size();
            if (size2 > 0) {
                int i3 = 0;
                do {
                    List<TeenBulletItemContainerView> list = this.c;
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TeenBulletItemContainerView teenBulletItemContainerView = new TeenBulletItemContainerView(context, null, 6);
                    C1310450k64 c1310450k64 = this.b;
                    ((ArrayList) this.c).size();
                    AuthorTeenBulletHelper authorTeenBulletHelper = new AuthorTeenBulletHelper(c1310450k64);
                    authorTeenBulletHelper.c = teenBulletItemContainerView;
                    authorTeenBulletHelper.b = CollectionsKt__CollectionsJVMKt.listOf(teenBulletItemContainerView);
                    teenBulletItemContainerView.b = authorTeenBulletHelper;
                    authorTeenBulletHelper.LJI();
                    ((ArrayList) this.d).add(authorTeenBulletHelper);
                    ((ArrayList) list).add(teenBulletItemContainerView);
                    i3++;
                } while (i3 < size2);
            }
            Iterator it = ((ArrayList) this.c).iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                View view2 = this.a;
                if ((view2 instanceof LinearLayout) && (viewGroup2 = (ViewGroup) view2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                }
                i4 = i5;
            }
            ((ArrayList) this.f).clear();
            for (int i6 = 0; i6 < iMin; i6++) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(userList, i6);
                if (orNull != null) {
                    View view3 = (View) ((ArrayList) this.c).get(i6);
                    ((ArrayList) this.f).add(view3);
                    View view4 = this.a;
                    if ((view4 instanceof LinearLayout) && (viewGroup = (ViewGroup) view4) != null) {
                        viewGroup.addView(view3, new LinearLayout.LayoutParams(-1, -2));
                    }
                    AbsTeenBulletItemHelper absTeenBulletItemHelper = (AbsTeenBulletItemHelper) ((ArrayList) this.d).get(i6);
                    absTeenBulletItemHelper.getClass();
                    absTeenBulletItemHelper.LIZIZ(orNull);
                } else {
                    return;
                }
            }
        }
    }
}
