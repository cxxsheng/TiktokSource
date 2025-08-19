package com.ss.android.ugc.aweme.skylight;

import X.C026S;
import X.C1IJ9;
import X.C2183741ARt;
import X.C2183751ARu;
import X.C2183781ARx;
import X.C2183801ARz;
import X.InterfaceC2183761ARv;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.experiment.SkylightBusinessBlacklistSettings;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SkylightTopServiceImpl implements ISkylightTopService {
    public static volatile SkylightTopServiceImpl LIZIZ;
    public boolean LIZ;

    public static SkylightTopServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SkylightTopServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SkylightTopServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.skylight.ISkylightTopService
    public final boolean isSkylightShowing(String tabId) {
        FragmentActivity fragmentActivity;
        Boolean bool;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.LIZ) {
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
                C026S c026s = (C026S) ViewModelProviders.of(fragmentActivity).get(C026S.class);
                c026s.getClass();
                LiveData liveData = (LiveData) ((LinkedHashMap) c026s.a).get(tabId);
                if (liveData != null && (bool = (Boolean) liveData.getValue()) != null) {
                    return bool.booleanValue();
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.skylight.ISkylightTopService
    public final C1IJ9 LIZ(String tabId, C2183751ARu params) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (ArraysKt___ArraysKt.contains((String[]) SkylightBusinessBlacklistSettings.LIZIZ.getValue(), params.LIZ)) {
            C2183801ARz c2183801ARz = C2183801ARz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create skylight failed, ");
            sb.append(params.LIZ);
            sb.append(" is in black list");
            c2183801ARz.LIZLLL("SkylightTopService", StringBuilderCache.release(sb));
            C2183781ARx.LIZ(1, params.LIZ, tabId, "in blacklist");
            return null;
        }
        this.LIZ = true;
        SkylightTopContainer skylightTopContainer = new SkylightTopContainer();
        skylightTopContainer.c = tabId;
        skylightTopContainer.d = params.LIZ;
        C2183741ARt c2183741ARt = new C2183741ARt(params.LIZIZ);
        skylightTopContainer.a = c2183741ARt;
        c2183741ARt.updateContentHeight(params.LJFF);
        C2183741ARt c2183741ARt2 = skylightTopContainer.a;
        if (c2183741ARt2 != null) {
            c2183741ARt2.setContainerManager$homepage_structure_release(skylightTopContainer);
        }
        InterfaceC2183761ARv interfaceC2183761ARv = params.LJ;
        if (interfaceC2183761ARv != null) {
            skylightTopContainer.LJII(interfaceC2183761ARv);
        }
        View view = params.LIZLLL;
        if (view != null) {
            skylightTopContainer.LJI(view);
        }
        ViewGroup viewGroup = params.LIZJ;
        if (viewGroup != null) {
            skylightTopContainer.LIZIZ(viewGroup);
        }
        Fragment fragment = params.LJI;
        C2183781ARx.LIZ(0, params.LIZ, tabId, "");
        return skylightTopContainer;
    }
}
