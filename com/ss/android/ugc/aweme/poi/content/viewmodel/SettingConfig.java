package com.ss.android.ugc.aweme.poi.content.viewmodel;

import X.C0TAY;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC693250R1c;
import X.InterfaceC716300RwX;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SettingConfig implements InterfaceC693250R1c {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Scene b;
    public EditPermissionModule c;
    public final C680150QfK d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SettingConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SettingConfig.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC693250R1c
    public final void onClick(View view) {
        Activity activityRequireActivity;
        FragmentActivity fragmentActivity;
        Scene scene = this.b;
        if (scene != null) {
            activityRequireActivity = scene.requireActivity();
        } else {
            activityRequireActivity = null;
        }
        if ((activityRequireActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityRequireActivity) != null) {
            if (this.c == null) {
                this.c = new EditPermissionModule(fragmentActivity, (VideoPublishEditModel) this.d.getValue(this, f[0]));
            }
            EditPermissionModule editPermissionModule = this.c;
            if (editPermissionModule != null) {
                editPermissionModule.LIZLLL(new C0TAY() { // from class: X.0S5v
                    @Override // X.C0TAY
                    public final void LIZ() {
                    }

                    @Override // X.C0TAY
                    public final void LIZIZ() {
                    }
                }, null, new ALambdaS848S0100000_17(this, 151));
            }
        }
    }

    public SettingConfig(ObjectContainer diContainer, Scene scene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = scene;
        this.d = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
    }
}
