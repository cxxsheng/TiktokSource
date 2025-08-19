package com.ss.android.ugc.gamora.editor.redpacket;

import X.C1385480m35;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditRedPacketApiImpl implements EditRedPacketApi {
    public static volatile EditRedPacketApiImpl b;
    public EditRedPacketViewModel a;

    public static EditRedPacketApiImpl LJ() {
        if (b == null) {
            synchronized (EditRedPacketApiImpl.class) {
                if (b == null) {
                    b = new EditRedPacketApiImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Rp() {
        this.a = null;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Rg() {
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            editRedPacketViewModel.Rg();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final boolean pi() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void ua() {
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            editRedPacketViewModel.ua();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void ze() {
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            editRedPacketViewModel.ze();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final MutableLiveData M8() {
        MutableLiveData mutableLiveData;
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel == null || (mutableLiveData = editRedPacketViewModel.g) == null) {
            return new MutableLiveData("");
        }
        return mutableLiveData;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final Map<String, String> Pg() {
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            return editRedPacketViewModel.Pg();
        }
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final boolean ba() {
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            return editRedPacketViewModel.ba();
        }
        return false;
    }

    public static EditRedPacketApi LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(EditRedPacketApi.class, false);
        if (serviceFromMap != null) {
            return (EditRedPacketApi) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void Xz(EditRedPacketViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void P81(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            editRedPacketViewModel.P81(text);
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi
    public final void h8(C1385480m35 bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        EditRedPacketViewModel editRedPacketViewModel = this.a;
        if (editRedPacketViewModel != null) {
            editRedPacketViewModel.h8(bean);
        }
    }
}
