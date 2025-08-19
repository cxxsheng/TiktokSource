package com.ss.android.ugc.aweme.shortvideo.permission;

import X.C425670Gfq;
import X.C746740TAv;
import X.C746760TAx;
import android.app.Activity;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class PublishAdvancedSettingsPanelManager$getInitAdvancedSettingsAction$1 extends FunctionReferenceImpl implements Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> {
    public PublishAdvancedSettingsPanelManager$getInitAdvancedSettingsAction$1(Object obj) {
        super(3, obj, PublishAdvancedSettingsPanelManager.class, "initAdvancedSettingsAction", "initAdvancedSettingsAction(ZILandroid/widget/PopupWindow$OnDismissListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, PopupWindow.OnDismissListener onDismissListener) {
        invoke(bool.booleanValue(), num.intValue(), onDismissListener);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i, PopupWindow.OnDismissListener onDismissListener) {
        C746760TAx c746760TAx;
        PublishSettingPanel publishSettingPanel;
        Lifecycle lifecycle;
        FragmentActivity fragmentActivity;
        C746760TAx c746760TAx2;
        PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = (PublishAdvancedSettingsPanelManager) this.receiver;
        publishAdvancedSettingsPanelManager.LJFF = z;
        DuetAndSharePermissionModel duetAndSharePermissionModel = publishAdvancedSettingsPanelManager.LJ;
        if (duetAndSharePermissionModel != null) {
            duetAndSharePermissionModel.LJIIIIZZ(z);
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (c746760TAx2 = publishAdvancedSettingsPanelManager.LIZLLL) != null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            List<C746740TAv> list = publishAdvancedSettingsPanelManager.LIZJ;
            Intrinsics.checkNotNull(list);
            String strLIZIZ = C425670Gfq.LIZIZ(publishAdvancedSettingsPanelManager.LIZIZ);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C746760TAx.LIZLLL(c746760TAx2, supportFragmentManager, list, strLIZIZ, z, i, onDismissListener, null, publishAdvancedSettingsPanelManager.LIZIZ, 64);
        }
        if (z && (c746760TAx = publishAdvancedSettingsPanelManager.LIZLLL) != null && (publishSettingPanel = c746760TAx.LIZ) != null && (lifecycle = publishSettingPanel.getLifecycle()) != null) {
            lifecycle.addObserver(publishAdvancedSettingsPanelManager.LJII);
        }
    }
}
