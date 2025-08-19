package com.ss.android.ugc.aweme.teen.creation.edit.sticker.info;

import X.C0SE6;
import X.C0SE8;
import X.C0SEA;
import X.C0SEB;
import X.C0SEP;
import X.C0SVZ;
import X.C0SWA;
import X.C0SWB;
import X.C410370FwG;
import X.C693740R2z;
import X.InterfaceC726810SWe;
import Y.AObjectS0S3201000_17;
import Y.AObjectS308S0100000_17;
import Y.ARunnableS2S0202000_17;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS0S0000003_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class EditInfoStickerViewModel extends JediViewModel<EditInfoStickerState> implements C0SEP, InterfaceC726810SWe {
    public EditInfoStickerScene a;

    @Override // X.C0SEP
    public final void WT() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(98));
    }

    public final EditInfoStickerScene Yk1() {
        EditInfoStickerScene editInfoStickerScene = this.a;
        if (editInfoStickerScene != null) {
            return editInfoStickerScene;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
        return null;
    }

    @Override // X.C0SEP
    public final void pausePlay() {
        C0SWB c0swbLLJJJIL = Yk1().LLJJJIL();
        if (c0swbLLJJJIL.f2199t) {
            c0swbLLJJJIL.LJIIJ();
        }
    }

    @Override // X.C0SEP
    public final boolean Os0() {
        InfoStickerEditView infoStickerEditView = Yk1().LLJJJIL().b;
        if (infoStickerEditView != null) {
            return infoStickerEditView.z;
        }
        return false;
    }

    @Override // X.C0SEP
    public final boolean Py() {
        InfoStickerEditView infoStickerEditView = Yk1().LLJJJIL().b;
        if (infoStickerEditView != null) {
            return infoStickerEditView.A;
        }
        return false;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditInfoStickerState(new C693740R2z(), null, null, null, null, null, null, null, null, null, null, null);
    }

    @Override // X.C0SEP
    public final boolean XY() {
        C0SWB c0swbLLJJJIL = Yk1().LLJJJIL();
        if (c0swbLLJJJIL.b.getStickNumber() < 30) {
            return false;
        }
        DmtToast.makeNegativeToast(c0swbLLJJJIL.b.getContext(), R.string.__res_0x7f11881f).show();
        return true;
    }

    @Override // X.C0SEP
    public final void TB() {
        InfoStickerEditView infoStickerEditView = Yk1().LLJJJIL().b;
        if (infoStickerEditView != null) {
            Iterator it = ((ArrayList) infoStickerEditView.i.LIZ).iterator();
            while (it.hasNext()) {
                C0SVZ c0svz = (C0SVZ) it.next();
                if (c0svz.c.isPin) {
                    infoStickerEditView.f12964J.LIZ(c0svz);
                    infoStickerEditView.LJIIIIZZ(c0svz);
                    c0svz.c.setPin(false);
                    FileUtils.LJIJI(c0svz.c.pinAlgorithmFile);
                    c0svz.c.setPinAlgorithmFile(null);
                }
            }
        }
    }

    @Override // X.InterfaceC726810SWe
    public final void I51(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setState(new ALambdaS901S0100000_17(item, 260));
    }

    @Override // X.InterfaceC726810SWe
    public final void Qn0(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setState(new ALambdaS901S0100000_17(item, 262));
    }

    @Override // X.InterfaceC726810SWe
    public final void w30(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setState(new ALambdaS901S0100000_17(item, 261));
    }

    @Override // X.C0SEP
    public final void Xo(boolean z) {
        C0SWA c0swa;
        InfoStickerEditView infoStickerEditView = Yk1().LLJJJIL().b;
        if (infoStickerEditView != null) {
            infoStickerEditView.k = z;
            if (!z) {
                C0SE6 c0se6 = infoStickerEditView.i;
                if (c0se6.LIZIZ != null) {
                    c0se6.LIZ();
                    infoStickerEditView.F.LIZIZ(true);
                    C0SEA c0sea = infoStickerEditView.i.LJII;
                    if (c0sea != null) {
                        if (c0sea.a == null) {
                            c0sea.a = new MutableLiveData<>();
                        }
                        MutableLiveData<Boolean> mutableLiveData = c0sea.a;
                        Intrinsics.checkNotNull(mutableLiveData);
                        mutableLiveData.postValue(Boolean.TRUE);
                    }
                    infoStickerEditView.invalidate();
                }
                if (infoStickerEditView.p != null && (c0swa = infoStickerEditView.F) != null && c0swa.LIZJ) {
                    c0swa.LIZIZ(true);
                }
            }
        }
    }

    @Override // X.C0SEP
    public final void o41(boolean z) {
        InfoStickerEditView infoStickerEditView = Yk1().LLJJJIL().b;
        if (infoStickerEditView != null) {
            C0SE6 c0se6 = infoStickerEditView.i;
            if (!C410370FwG.LIZ(c0se6.LIZ)) {
                Iterator it = ((ArrayList) c0se6.LIZ).iterator();
                while (it.hasNext()) {
                    C0SVZ c0svz = (C0SVZ) it.next();
                    if (z || !c0svz.c.isLyric()) {
                        C0SEB.LIZ("infosep#clearAllSticker", c0se6.LJ, new AObjectS308S0100000_17(c0svz, 37));
                        it.remove();
                        C0SE8 c0se8 = c0se6.LJFF;
                        if (c0se8 != null) {
                            c0se8.LIZ(c0svz.c);
                        }
                    }
                }
                c0se6.LIZIZ = null;
            }
        }
    }

    public final void Zk1(float f, float f2, float f3) {
        setState(new ALambdaS0S0000003_17(f, f2, f3, 1));
    }

    @Override // X.C0SEP
    public final void il(int i, int i2, int[] margins) {
        Intrinsics.checkNotNullParameter(margins, "margins");
        EditInfoStickerScene editInfoStickerSceneYk1 = Yk1();
        editInfoStickerSceneYk1.getClass();
        C0SWB c0swbLLJJJIL = editInfoStickerSceneYk1.LLJJJIL();
        if (c0swbLLJJJIL.k != null) {
            TimonTransmit.android_view_View_post(c0swbLLJJJIL.w, new ARunnableS2S0202000_17(c0swbLLJJJIL, i, i2, margins, 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0SEP
    public final C0SVZ uQ0(int i, String str, String str2, String str3) {
        C0SWB c0swbLLJJJIL = Yk1().LLJJJIL();
        if (c0swbLLJJJIL.b.getStickNumber() >= 30) {
            DmtToast.makeNegativeToast(c0swbLLJJJIL.b.getContext(), R.string.__res_0x7f11881f).show();
            return null;
        }
        InfoStickerEditView infoStickerEditView = c0swbLLJJJIL.b;
        infoStickerEditView.LIZJ();
        C0SE6 c0se6 = infoStickerEditView.i;
        C0SVZ c0svz = c0se6.LIZIZ;
        if (c0svz != null && c0svz.e) {
            c0svz.e = false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0SEB.LIZ("infosep#addInfoSticker", c0se6.LJ, new AObjectS0S3201000_17(c0se6, str2, str, str3, objectRef, i, 1));
        C0SVZ c0svz2 = (C0SVZ) objectRef.element;
        infoStickerEditView.invalidate();
        return c0svz2;
    }
}
