package com.ss.android.ugc.aweme.sidebar;

import X.AbstractC21647719h2;
import X.InterfaceC1853410yDo;
import X.InterfaceC853080XRv;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class AbsHomeSideBarFragment extends CommonPageFragment implements InterfaceC853080XRv, InterfaceC1853410yDo {
    public static final /* synthetic */ int w = 0;
    public boolean f;
    public String l;
    public boolean o;
    public int p;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC21647719h2 f12654t;
    public String c = "";
    public String d = "none";
    public String e = "";
    public String g = "";
    public String h = "";
    public String j = "";
    public String k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f12653m = "none";
    public String n = "none";
    public String q = "";
    public final List<Integer> u = new ArrayList();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(586));

    public abstract String getEnterMethod();

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sidebar/AbsHomeSideBarFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsHomeSideBarFragment";
    }

    public abstract String uV();

    public final AbstractC21647719h2 getScrollStateManager() {
        AbstractC21647719h2 abstractC21647719h2 = this.f12654t;
        if (abstractC21647719h2 != null) {
            return abstractC21647719h2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
        return null;
    }

    @Override // X.InterfaceC853080XRv
    public final void yL() {
        String str;
        String str2 = this.g;
        if (this.e.length() == 0) {
            str = "slide";
        } else {
            str = this.e;
        }
        String str3 = this.k;
        if (str3.length() == 0) {
            str3 = this.d;
        }
        SideBarMobHelper.LJIIIIZZ(str2, str, str3, this.h, this.l);
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b337213", (String) null);
    }

    @Override // X.InterfaceC853080XRv
    public final void vm(String str) {
        String str2 = this.g;
        String str3 = this.f12653m;
        String str4 = this.k;
        if (str4.length() == 0) {
            str4 = this.d;
        }
        if (str == null) {
            str = this.f12653m;
        }
        SideBarMobHelper.LJIIIZ(str2, str3, str4, str, this.h);
    }
}
