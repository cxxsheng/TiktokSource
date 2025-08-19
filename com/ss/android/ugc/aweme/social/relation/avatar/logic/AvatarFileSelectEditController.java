package com.ss.android.ugc.aweme.social.relation.avatar.logic;

import X.C536370Ku0;
import X.C536390Ku2;
import X.C536420Ku5;
import X.C536580KuL;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ISingleCreationService;
import com.ss.android.ugc.aweme.social.relation.avatar.composer.AvatarFileAlbumChooser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AvatarFileSelectEditController implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C536420Ku5 b;
    public Function1<? super C536580KuL, Unit> c;
    public AvatarFileAlbumChooser d;
    public Activity e;
    public boolean f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        C536390Ku2.LIZ("AvatarFileSelectEditController onDestroy");
        this.e = null;
        this.c = null;
        this.a.getLifecycle().removeObserver(this);
        this.f = false;
    }

    public final void LIZIZ(Activity activity) {
        if (activity == null) {
            return;
        }
        this.e = activity;
        if (!this.f) {
            this.f = true;
            this.a.getLifecycle().addObserver(this);
        }
        if (this.d == null) {
            this.d = new AvatarFileAlbumChooser(this.a, this.b);
        }
        AvatarFileAlbumChooser avatarFileAlbumChooser = this.d;
        if (avatarFileAlbumChooser != null) {
            avatarFileAlbumChooser.d = new ALambdaS485S0200000_12(this, activity, 308);
        }
        AvatarFileAlbumChooser avatarFileAlbumChooser2 = this.d;
        if (avatarFileAlbumChooser2 != null) {
            avatarFileAlbumChooser2.LJFF(activity);
        }
    }

    public AvatarFileSelectEditController(LifecycleOwner lifecycleOwner, C536420Ku5 mobParam) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.a = lifecycleOwner;
        this.b = mobParam;
    }

    public static boolean LIZ(Activity activity, C536370Ku0 c536370Ku0) {
        IExternalService orNull;
        ISingleCreationService iSingleCreationServiceSingleCreationService;
        if (activity.isFinishing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("act ");
            sb.append(activity.getClass().getSimpleName());
            sb.append(" skip is isFinishing");
            C536390Ku2.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (c536370Ku0.LIZIZ != 1 || (orNull = IExternalService.Companion.getOrNull()) == null || (iSingleCreationServiceSingleCreationService = orNull.singleCreationService()) == null || !iSingleCreationServiceSingleCreationService.isRecordPageCompat(activity)) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("act ");
        sb2.append(activity.getClass().getSimpleName());
        sb2.append(" skip from camera");
        C536390Ku2.LIZ(StringBuilderCache.release(sb2));
        return false;
    }
}
