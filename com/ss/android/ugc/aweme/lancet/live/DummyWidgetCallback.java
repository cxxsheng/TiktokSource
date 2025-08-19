package com.ss.android.ugc.aweme.lancet.live;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DummyWidgetCallback implements Widget.WidgetCallback {
    public static final DummyWidgetCallback INSTANCE = new DummyWidgetCallback();

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public void startActivity(Intent intent) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public void startActivity(Intent intent, Bundle bundle) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public void startActivityForResult(Intent intent, int i) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    @Deprecated(message = "Deprecated in Java")
    public Fragment getFragment() {
        return DummyWidgetManager.INSTANCE;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public WidgetManager getWidgetManager() {
        return DummyWidgetManager.INSTANCE;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public <T extends ViewModel> T getViewModel(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.l.DummyWidgetCallback", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget.WidgetCallback
    public <T extends ViewModel> T getViewModel(Class<T> clazz, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (T) factory.create(clazz);
    }
}
