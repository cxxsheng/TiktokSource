package com.ss.android.ugc.aweme.music.uipack.panel.local;

import X.C1DTO;
import X.InterfaceC2259871DQo;
import X.InterfaceC2260511DTa;
import X.InterfaceC2260791DUc;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ImportHelper {
    public final InterfaceC2260511DTa LIZ;
    public final C1DTO LIZIZ;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> LIZJ;
    public View LIZLLL;
    public ViewGroup LJ;
    public TextView LJFF;
    public ImportMediaListView LJI;
    public boolean LJII;
    public InterfaceC2259871DQo LJIIIIZZ;
    public InterfaceC2260791DUc LJIIIZ;
    public final Lazy LJIIJ;

    public ImportHelper(InterfaceC2260511DTa musicPanelListConfig, C1DTO configData, MutableLiveData<Triple<Integer, Integer, Intent>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.LIZ = musicPanelListConfig;
        this.LIZIZ = configData;
        this.LIZJ = mutableLiveData;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 361));
    }
}
