package com.ss.android.ugc.aweme.teen.edit.sticker.utils;

import X.C0S1H;
import X.C0SEB;
import X.C0SVZ;
import X.C0SW8;
import X.C0SWG;
import X.C2200071Aws;
import X.C421590GYg;
import X.InterfaceC726980SWv;
import Y.ACallableS404S0100000_17;
import Y.ARunnableS14S0110000_17;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.StickerPinLoadingDialog;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class PinHelper {
    public final C2200071Aws LIZ;
    public final C0S1H LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public C0SVZ LJ;
    public final C0SW8 LJFF;
    public InterfaceC726980SWv LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public StickerPinLoadingDialog LJIIIZ;
    public final C0SWG LJIIJ;

    public final void LIZ(C0SVZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C0SEB.LIZ("", this.LIZIZ, new ALambdaS901S0100000_17(item, 264));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0SWG] */
    public PinHelper(C2200071Aws c2200071Aws, C0S1H veEditor, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c2200071Aws;
        this.LIZIZ = veEditor;
        this.LIZJ = "";
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJFF = (C0SW8) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C0SW8.class);
        this.LJIIJ = new VECommonCallback() { // from class: X.0SWG
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != 4098) {
                    if (i == 4132) {
                        final PinHelper pinHelper = this.LIZ;
                        pinHelper.LJII = false;
                        C0SEB.LIZ("", pinHelper.LIZIZ, new ALambdaS901S0100000_17(pinHelper, 265));
                        pinHelper.LIZIZ.LLIZLLLIL(pinHelper.LJIIIIZZ, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0SWO
                            @Override // X.InterfaceC730860Sev
                            public final void LIZ(int i3) {
                                pinHelper.LIZIZ.play();
                                InterfaceC726980SWv interfaceC726980SWv = pinHelper.LJI;
                                if (interfaceC726980SWv != null) {
                                    C726880SWl c726880SWl = (C726880SWl) interfaceC726980SWv;
                                    TimonTransmit.android_view_View_post(c726880SWl.LIZ.b, new ARunnableS14S0110000_17(c726880SWl, 1));
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                PinHelper pinHelper2 = this.LIZ;
                if (!pinHelper2.LJII) {
                    return;
                }
                Task.call(new ACallableS404S0100000_17(pinHelper2, 10), Task.UI_THREAD_EXECUTOR);
            }
        };
    }
}
