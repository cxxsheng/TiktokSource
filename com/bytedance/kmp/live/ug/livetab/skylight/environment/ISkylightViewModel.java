package com.bytedance.kmp.live.ug.livetab.skylight.environment;

import X.C371760Eb5;
import X.C384370EvQ;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public class ISkylightViewModel {
    public static final Companion Companion = new Companion();

    public void LJII() {
    }

    public void LJIIIIZZ(C384370EvQ refreshInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
    }

    public SkylightTabsViewModel LJIIIZ() {
        return null;
    }

    public void LJIIJ() {
    }

    public void LJIIJJI(C384370EvQ refreshInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
    }

    public KMPTabUIInfo LJIIL(int i) {
        return null;
    }

    public static final class Companion {
        public final KSerializer<ISkylightViewModel> serializer() {
            return C371760Eb5.LIZ;
        }
    }

    public ISkylightViewModel() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public ISkylightViewModel(int i) {
    }
}
