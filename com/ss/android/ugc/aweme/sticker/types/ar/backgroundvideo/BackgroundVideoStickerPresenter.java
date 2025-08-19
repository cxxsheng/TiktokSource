package com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo;

import X.C0GR4;
import X.C0GX3;
import X.C0R66;
import X.C0RL9;
import X.C0RQ2;
import X.C0RQX;
import X.C1FCJ;
import X.C1FCM;
import X.C1FD6;
import X.C1FD7;
import X.C1FD9;
import X.C1FDA;
import X.C1FDD;
import X.C1FDG;
import X.C1FDH;
import X.C1FDK;
import X.C2307291FCy;
import X.C414580G7h;
import X.C700330RSi;
import X.InterfaceC1826580xWX;
import X.InterfaceC699540RPh;
import X.InterfaceC700130RRo;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.sticker.utils.PermissionUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BackgroundVideoStickerPresenter extends C0RQ2 implements StickerViewStateListener, InterfaceC1826580xWX, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int A = 0;
    public final FragmentActivity b;
    public final InterfaceC700130RRo c;
    public final String d;
    public final C0GX3 e;
    public final Supplier<InterfaceC699540RPh> f;
    public final C1FDK g;
    public final C1FDD h;
    public final C1FD7 i;
    public final C1FD9 j;
    public final C1FDA k;
    public final C1FDG l;

    /* renamed from: m, reason: collision with root package name */
    public final C1FDH f12848m;
    public final Function1<Integer, Unit> n;
    public final boolean o;
    public String p;
    public C1FCM q;
    public boolean r;
    public Effect s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12849t;
    public final List<String> u;
    public boolean v;
    public boolean w;
    public final Lazy x;
    public int y;
    public final Lazy z;

    public BackgroundVideoStickerPresenter() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.r;
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        this.r = false;
        C1FCM c1fcm = this.q;
        if (c1fcm != null) {
            c1fcm.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.f.get().te();
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.s = null;
        this.p = "";
        this.f.get().LIZIZ();
        C1FCM c1fcm = this.q;
        if (c1fcm != null) {
            c1fcm.LJIILLIIL();
        }
        LJJIIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C0GX3 c0gx3 = this.e;
        if (c0gx3 == null) {
            KeyEventDispatcher.Component component = this.b;
            if (!(component instanceof C0GX3) || (c0gx3 = (C0GX3) component) == null) {
                return;
            }
        }
        c0gx3.X((C0GR4) this.z.getValue());
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C1FCM c1fcm;
        InterfaceC700130RRo interfaceC700130RRo = this.c;
        if ((interfaceC700130RRo == null || (Intrinsics.areEqual(interfaceC700130RRo.getCurrentEffect(), this.s) && this.s != null)) && (c1fcm = this.q) != null) {
            this.r = true;
            c1fcm.LJIILJJIL(this.f12849t, null, null);
            if (true ^ ((ArrayList) this.u).isEmpty()) {
                c1fcm.LJIILLIIL.scrollToPosition(0);
            }
        }
    }

    public final void LJIIIIZZ() {
        String effectId;
        C1FCM c1fcm;
        if (!this.v || this.w || ((c1fcm = this.q) != null && c1fcm.LIZ.getWindowVisibility() == 0)) {
            LJIL();
            C2307291FCy c2307291FCy = (C2307291FCy) this.x.getValue();
            c2307291FCy.LIZIZ();
            c2307291FCy.LIZ = UGCMonitor.TYPE_VIDEO;
            c2307291FCy.LIZIZ = System.currentTimeMillis();
            Effect effect = this.s;
            if (effect == null || (effectId = effect.getEffectId()) == null) {
                effectId = "";
            }
            c2307291FCy.LJIIJ = effectId;
            c2307291FCy.LJI = this.i.LIZJ();
            C1FD7 c1fd7 = this.i;
            c1fd7.LJ(c1fd7.LIZJ(), new BackgroundVideoStickerPresenter$initBar$2(this));
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJIJ(session.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f12849t = false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f12849t = true;
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE && this.s != null && !this.r) {
            LJIIIIZZ();
        }
    }

    public final void LJIIIZ(boolean z) {
        String str;
        if (this.y == 0) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "album";
        }
        if (z) {
            Effect effect = this.s;
            if (effect != null) {
                this.h.LIZIZ(FaceStickerBean.sCurPropSource, effect, str);
                return;
            }
            return;
        }
        Effect effect2 = this.s;
        if (effect2 != null) {
            this.h.LIZ(FaceStickerBean.sCurPropSource, effect2, str);
        }
        this.y = 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Effect effect;
        View viewLIZ;
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        ViewStubCompat viewStubCompat = (ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.y_k_res_0x7f0aa4dd);
        if (viewStubCompat != null && (viewLIZ = viewStubCompat.LIZ()) != null) {
            this.q = new C1FCM(viewLIZ, null, null, false, null, null, null, null, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.pld), null, this.b, null, new C1FCJ() { // from class: X.1FCv
                @Override // X.C1FCJ
                public final void LIZ() {
                }

                @Override // X.C1FCJ
                public final void LIZJ(boolean z, UploadPicData selectData, List<MediaData> mediaList, Map<UploadPicData, Integer> uploadPicDataList) {
                    Intrinsics.checkNotNullParameter(selectData, "selectData");
                    Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                    Intrinsics.checkNotNullParameter(uploadPicDataList, "uploadPicDataList");
                }

                @Override // X.C1FCJ
                public final void LJFF() {
                }

                @Override // X.C1FCJ
                public final void LJI(List<MediaData> imageList) {
                    Intrinsics.checkNotNullParameter(imageList, "imageList");
                }

                @Override // X.C1FCJ
                public final void LJJLIIIJLLLLLLLZ() {
                }

                @Override // X.C1FCJ
                public final void LIZLLL() {
                    BackgroundVideoStickerPresenter backgroundVideoStickerPresenter = this.LIZ;
                    backgroundVideoStickerPresenter.p = "";
                    Effect effect2 = backgroundVideoStickerPresenter.s;
                    if (effect2 != null) {
                        backgroundVideoStickerPresenter.f.get().LIZ(effect2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r4
                  0x002e: PHI (r4v7 X.0GX3) = (r4v6 X.0GX3), (r4v9 X.0GX3) binds: [B:5:0x0022, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0095 A[PHI: r4
                  0x0095: PHI (r4v2 X.0GX3) = (r4v1 X.0GX3), (r4v4 X.0GX3) binds: [B:18:0x0089, B:22:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C1FCJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(boolean r19) {
                    /*
                        r18 = this;
                        r3 = r18
                        com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter r2 = r3.LIZ
                        X.1FD9 r0 = r2.j
                        android.os.Bundle r5 = r0.LIZIZ()
                        com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum r0 = com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum.INSTANCE
                        boolean r0 = r0.enable()
                        r1 = 1
                        r7 = 0
                        r6 = 10002(0x2712, float:1.4016E-41)
                        if (r0 == 0) goto L7d
                        X.1FD5 r4 = X.C1FDU.LIZ()
                        androidx.fragment.app.FragmentActivity r0 = r2.b
                        com.ss.android.ugc.aweme.services.composer.common.Creation r5 = r4.LIZJ(r0, r5, r6)
                        X.0GX3 r4 = r2.e
                        if (r4 != 0) goto L2e
                        androidx.fragment.app.FragmentActivity r4 = r2.b
                        boolean r0 = r4 instanceof X.C0GX3
                        if (r0 == 0) goto L44
                        X.0GX3 r4 = (X.C0GX3) r4
                        if (r4 == 0) goto L44
                    L2e:
                        kotlin.Lazy r0 = r2.z
                        java.lang.Object r0 = r0.getValue()
                        X.0GR4 r0 = (X.C0GR4) r0
                        r4.X(r0)
                        kotlin.Lazy r0 = r2.z
                        java.lang.Object r0 = r0.getValue()
                        X.0GR4 r0 = (X.C0GR4) r0
                        r4.LLIIZ(r0)
                    L44:
                        com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                        com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r7, r1, r7)
                        com.ss.android.ugc.aweme.services.composer.IComposerService r6 = r0.composerService()
                        androidx.fragment.app.FragmentActivity r7 = r2.b
                        com.ss.ugc.aweme.creation.album.AlbumComposer r8 = r5.getAlbum()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                        com.ss.ugc.aweme.EditorComposer r9 = r5.getInfiniEditor()
                        com.ss.ugc.aweme.creation.publish.PublishComposer r10 = r5.getPublish()
                        com.ss.ugc.aweme.creation.BizData r11 = r5.getBizData()
                        r12 = 0
                        r16 = 480(0x1e0, float:6.73E-43)
                        r13 = r12
                        r14 = r12
                        r15 = r12
                        r17 = r12
                        com.ss.android.ugc.aweme.services.composer.IComposerService.DefaultImpls.startAlbum$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                    L6e:
                        X.1FDG r0 = r2.l
                        if (r0 == 0) goto L75
                        r0.LIZIZ()
                    L75:
                        com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter r0 = r3.LIZ
                        r0.y = r1
                        r0.LJIIIZ(r1)
                        return
                    L7d:
                        X.1FD5 r4 = X.C1FDU.LIZ()
                        androidx.fragment.app.FragmentActivity r0 = r2.b
                        android.content.Intent r5 = r4.LIZ(r0, r5, r6)
                        X.0GX3 r4 = r2.e
                        if (r4 != 0) goto L95
                        androidx.fragment.app.FragmentActivity r4 = r2.b
                        boolean r0 = r4 instanceof X.C0GX3
                        if (r0 == 0) goto Lab
                        X.0GX3 r4 = (X.C0GX3) r4
                        if (r4 == 0) goto Lab
                    L95:
                        kotlin.Lazy r0 = r2.z
                        java.lang.Object r0 = r0.getValue()
                        X.0GR4 r0 = (X.C0GR4) r0
                        r4.X(r0)
                        kotlin.Lazy r0 = r2.z
                        java.lang.Object r0 = r0.getValue()
                        X.0GR4 r0 = (X.C0GR4) r0
                        r4.LLIIZ(r0)
                    Lab:
                        androidx.fragment.app.FragmentActivity r0 = r2.b
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r0, r5, r6)
                        goto L6e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2307261FCv.LIZIZ(boolean):void");
                }

                @Override // X.C1FCJ
                public final void LJ(UploadPicData uploadPicData, C1FCK c1fck) {
                    if (uploadPicData != null) {
                        BackgroundVideoStickerPresenter backgroundVideoStickerPresenter = this.LIZ;
                        backgroundVideoStickerPresenter.f12848m.LIZ(uploadPicData.toMediaModel(), new ALambdaS272S0300000_50(c1fck, uploadPicData, backgroundVideoStickerPresenter, 22), new ALambdaS522S0200000_50(c1fck, backgroundVideoStickerPresenter, 54));
                    }
                }
            }, this.o, 34302);
        }
        if (C414580G7h.LIZ && (effect = this.s) != null && C0RQX.LJIJ(effect) && this.s != null && !this.r) {
            LJIIIIZZ();
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        PermissionUtilsKt.ensureStoragePermission$default(this.b, null, null, null, new ALambdaS541S0200000_16(this, session, 99), 12, null);
    }

    public final void LJIIJ(int i, int i2, Intent intent, Function1<? super Intent, C0RL9> function1) {
        if (i == 10002) {
            C1FDG c1fdg = this.l;
            if (c1fdg != null) {
                c1fdg.LIZ();
            }
            if (i2 == -1 && intent != null) {
                C0RL9 c0rl9Invoke = function1.invoke(intent);
                String str = c0rl9Invoke.LIZ;
                String str2 = c0rl9Invoke.LIZIZ;
                String str3 = c0rl9Invoke.LIZJ;
                if (str3 != null) {
                    this.p = str3;
                }
                if (str != null) {
                    if (str2 != null) {
                        this.f.get().LIZLLL(str, str2);
                    }
                    this.g.LIZ(str);
                }
            }
            this.f.get().LJ();
            if (((ArrayList) this.u).contains(this.p)) {
                C1FCM c1fcm = this.q;
                if (c1fcm != null) {
                    c1fcm.LJIIJ(this.p);
                }
            } else {
                C1FCM c1fcm2 = this.q;
                if (c1fcm2 != null) {
                    c1fcm2.LJIILLIIL();
                }
            }
            LJIIIZ(false);
        }
    }

    public BackgroundVideoStickerPresenter(FragmentActivity activity, ObjectContainer diContainer, InterfaceC700130RRo interfaceC700130RRo, String str, C0GX3 c0gx3, Supplier bgvProcessorSupplier, C1FDK uploadPicStickerListener, C1FDD mobHelper, C1FD7 mediaLoader, C1FD9 choosePhotoPackager, C1FDA cutVideoPackager, C1FDG c1fdg) {
        C1FD6 uploadStickerChecker = C1FD6.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bgvProcessorSupplier, "bgvProcessorSupplier");
        Intrinsics.checkNotNullParameter(uploadPicStickerListener, "uploadPicStickerListener");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(mediaLoader, "mediaLoader");
        Intrinsics.checkNotNullParameter(choosePhotoPackager, "choosePhotoPackager");
        Intrinsics.checkNotNullParameter(cutVideoPackager, "cutVideoPackager");
        Intrinsics.checkNotNullParameter(uploadStickerChecker, "uploadStickerChecker");
        this.b = activity;
        this.c = interfaceC700130RRo;
        this.d = str;
        this.e = c0gx3;
        this.f = bgvProcessorSupplier;
        this.g = uploadPicStickerListener;
        this.h = mobHelper;
        this.i = mediaLoader;
        this.j = choosePhotoPackager;
        this.k = cutVideoPackager;
        this.l = c1fdg;
        this.f12848m = uploadStickerChecker;
        this.n = null;
        this.o = false;
        this.p = "";
        this.u = new ArrayList();
        this.w = true;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(555));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 308));
        C0R66.LJIIIIZZ(diContainer, activity).getLifecycle().addObserver(this);
    }
}
