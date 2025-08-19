package defpackage;

import X.C1148920ftX;
import X.C1251120iYN;
import X.InterfaceC1252720iax;
import android.app.Activity;
import android.net.Uri;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetSplashActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class e3 implements InterfaceC1252720iax {
    public static final e3 LIZ = new e3();

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final String getName() {
        return "IMFriendsWidgetBizLaunchModeInfoGetter";
    }

    public final boolean LJ(Activity activity) {
        if (Intrinsics.areEqual(activity.getClass().getName(), IMWidgetSplashActivity.class.getName())) {
            if (activity.getIntent().getStringExtra("launch_mode") == null) {
                Uri data = activity.getIntent().getData();
                if (data != null && data.getQueryParameter("launch_mode") != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
        Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
        if (LJ(launchedActivity)) {
            return new C1148920ftX("desktop_widget");
        }
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZLLL(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
        Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
        if (LJ(launchedActivity)) {
            return new C1148920ftX("desktop_widget");
        }
        return null;
    }
}
