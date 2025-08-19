package com.ss.android.ugc.aweme.davinci.bottom.funchandler;

import X.C0SHR;
import X.C0SU7;
import X.C711600Rox;
import X.C721200SAp;
import X.InterfaceC744940T3x;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.vesdk.VEEditor;
import com.ss.ugc.android.editor.base.view.WaitingDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class VideoFunctionHandler$onHandleClicked$8 implements C0SHR {
    public boolean LIZ;
    public final /* synthetic */ Ref.ObjectRef<WaitingDialog> LIZIZ;
    public final /* synthetic */ Ref.BooleanRef LIZJ;
    public final /* synthetic */ VideoFunctionHandler LIZLLL;
    public final /* synthetic */ Ref.BooleanRef LJ;
    public final /* synthetic */ long LJFF;

    @Override // X.C0SHR
    public final boolean isCanceled() {
        return this.LIZ;
    }

    @Override // X.C0SHR
    public final void LIZLLL() {
        WaitingDialog waitingDialog = this.LIZIZ.element;
        if (waitingDialog != null) {
            waitingDialog.dismissAllowingStateLoss();
        }
        this.LIZLLL.LJI = false;
    }

    @Override // X.C0SHR
    public final void LIZ(double d) {
        if (d == 1.0d) {
            this.LJ.element = true;
        }
        WaitingDialog waitingDialog = this.LIZIZ.element;
        if (waitingDialog != null) {
            waitingDialog.setProgress((int) (d * 100));
        }
    }

    @Override // X.C0SHR
    public final void LIZIZ(int i) {
        AdvancedEditMobHelperKt.LJJJJI(0, "", System.currentTimeMillis() - this.LJFF, 0);
        if (!this.LIZJ.element) {
            if (i != 0) {
                if (i == 1) {
                    C0SU7.LIZIZ(R.string.__res_0x7f110373);
                    return;
                }
                return;
            }
            C0SU7.LIZIZ(R.string.__res_0x7f110374);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.fragment.app.Fragment, com.ss.ugc.android.editor.base.view.WaitingDialog] */
    @Override // X.C0SHR
    public final void LJ(final VEEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Ref.ObjectRef<WaitingDialog> objectRef = this.LIZIZ;
        ?? waitingDialog = new WaitingDialog();
        final VideoFunctionHandler videoFunctionHandler = this.LIZLLL;
        final Ref.ObjectRef<WaitingDialog> objectRef2 = this.LIZIZ;
        final Ref.BooleanRef booleanRef = this.LJ;
        final long j = this.LJFF;
        waitingDialog.setProgressTip(videoFunctionHandler.LIZ.getResources().getString(R.string.__res_0x7f110376));
        waitingDialog.setCancelCallback(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.davinci.bottom.funchandler.VideoFunctionHandler$onHandleClicked$8$onReverseStart$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                editor.destroy();
                WaitingDialog waitingDialog2 = objectRef2.element;
                if (waitingDialog2 != null) {
                    waitingDialog2.dismissAllowingStateLoss();
                }
                if (!booleanRef.element) {
                    C0SU7.LIZIZ(R.string.__res_0x7f110373);
                }
                VideoFunctionHandler videoFunctionHandler2 = videoFunctionHandler;
                videoFunctionHandler2.LJI = false;
                this.LIZ = true;
                InterfaceC744940T3x interfaceC744940T3xLJ = videoFunctionHandler2.LJ();
                if (interfaceC744940T3xLJ != null) {
                    AdvancedEditMobHelperKt.LJIJJLI(interfaceC744940T3xLJ, C711600Rox.LIZ(videoFunctionHandler.LIZLLL()));
                }
                AdvancedEditMobHelperKt.LJJJJI(2, "", System.currentTimeMillis() - j, null);
                return Unit.INSTANCE;
            }
        });
        C721200SAp c721200SAp = WaitingDialog.Companion;
        FragmentManager supportFragmentManager = videoFunctionHandler.LIZ.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        c721200SAp.getClass();
        if (!waitingDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add((Fragment) waitingDialog, "WaitingDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        objectRef.element = waitingDialog;
        this.LIZJ.element = true;
    }

    @Override // X.C0SHR
    public final void LIZJ(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        AdvancedEditMobHelperKt.LJJJJI(1, errorMsg, System.currentTimeMillis() - this.LJFF, Integer.valueOf(i));
        C0SU7.LIZIZ(R.string.__res_0x7f110375);
    }

    public VideoFunctionHandler$onHandleClicked$8(Ref.ObjectRef<WaitingDialog> objectRef, Ref.BooleanRef booleanRef, VideoFunctionHandler videoFunctionHandler, Ref.BooleanRef booleanRef2, long j) {
        this.LIZIZ = objectRef;
        this.LIZJ = booleanRef;
        this.LIZLLL = videoFunctionHandler;
        this.LJ = booleanRef2;
        this.LJFF = j;
    }
}
