package com.ss.android.ugc.aweme.album.ui.fragment.folder;

import X.C0QM5;
import X.C1AO0;
import X.C426210Ggi;
import X.C541620L5x;
import X.C680400Qfj;
import X.InterfaceC540200L0l;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.PermissionState;
import com.ss.android.ugc.aweme.widgetcompat.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public abstract class AlbumFolderPage extends C426210Ggi {
    public View d;
    public boolean e;
    public InterfaceC540200L0l f;
    public LifecycleOwner g;
    public boolean h;
    public Scene k;
    public Fragment l;
    public int j = -1;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8593m = LazyKt__LazyJVMKt.lazy((AlbumFolderPage$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AlbumFolderPage$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    public abstract void AV();

    public void uV() {
    }

    public abstract C541620L5x vV(int i, int i2);

    public abstract void xV();

    public int zV() {
        return R.layout.__res_0x7f0d1e5f;
    }

    public final ChooseMediaViewModel wV() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Scene scene = this.k;
        if (scene != null && (lifecycle = scene.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED)) {
            Scene scene2 = this.k;
            if (scene2 != null) {
                if (Intrinsics.areEqual("choose_media_view_model_lite", (Object) null)) {
                    JediViewModel jediViewModelLIZIZ = C680400Qfj.LIZIZ(scene2, scene2, SceneExtensionsKt.LJ(scene2)).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
                    Intrinsics.checkNotNull(jediViewModelLIZIZ);
                    return (ChooseMediaViewModel) jediViewModelLIZIZ;
                }
                JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(scene2, scene2, SceneExtensionsKt.LJ(scene2)).LIZ(ChooseMediaViewModel.class);
                Intrinsics.checkNotNull(jediViewModelLIZ);
                return (ChooseMediaViewModel) jediViewModelLIZ;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        if (Intrinsics.areEqual("choose_media_view_model_lite", (Object) null)) {
            JediViewModel jediViewModelLIZIZ2 = C1AO0.LIZ(requireActivity()).LIZIZ(ChooseMediaViewModel.class, "choose_media_view_model_lite");
            Intrinsics.checkNotNull(jediViewModelLIZIZ2);
            return (ChooseMediaViewModel) jediViewModelLIZIZ2;
        }
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ(requireActivity()).LIZ(ChooseMediaViewModel.class);
        Intrinsics.checkNotNull(jediViewModelLIZ2);
        return (ChooseMediaViewModel) jediViewModelLIZ2;
    }

    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = C0QM5.LIZIZ(getActivity(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d201d, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = arguments.getInt("key_support_flag", -1);
            arguments.getBoolean("extra_show_gif", false);
        }
        View view = this.d;
        Intrinsics.checkNotNull(view);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lfy);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
        C541620L5x c541620L5xVV = vV(this.j, zV());
        if (c541620L5xVV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageAlbumAdapter");
            c541620L5xVV = null;
        }
        recyclerView.setAdapter(c541620L5xVV);
        View view2 = this.d;
        Intrinsics.checkNotNull(view2);
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0QLu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = this.a.d;
                Intrinsics.checkNotNull(view3);
                Intrinsics.checkNotNull(this.a.d);
                view3.setTranslationY(-r0.getHeight());
            }
        });
        xV();
        if (this.e) {
            wV().Al1(PermissionState.Denied.INSTANCE);
            C0QM5.LIZLLL(wV(), this, new ALambdaS847S0100000_16(this, 220));
        } else {
            uV();
        }
        return this.d;
    }
}
