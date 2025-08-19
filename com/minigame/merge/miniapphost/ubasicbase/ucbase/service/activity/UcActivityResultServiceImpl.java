package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity;

import X.C0J2A;
import X.C0J47;
import X.InterfaceC484190Is2;
import android.content.Intent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UcActivityResultServiceImpl extends ActivityResultService {
    public final BdpAppContext a;
    public final C0J47 b;
    public final LinkedList<InterfaceC484190Is2> list;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0J47] */
    public UcActivityResultServiceImpl(BdpAppContext ucAppContext) {
        super(ucAppContext);
        Intrinsics.checkNotNullParameter(ucAppContext, "ucAppContext");
        this.a = ucAppContext;
        this.list = new LinkedList<>();
        this.b = new InterfaceC484190Is2() { // from class: X.0J47
            @Override // X.InterfaceC484190Is2
            public final boolean LIZ(int i, int i2, Intent intent) {
                Iterator<InterfaceC484190Is2> it = this.LIZ.list.iterator();
                boolean zLIZ = false;
                while (it.hasNext() && !(zLIZ = it.next().LIZ(i, i2, intent))) {
                }
                this.LIZ.list.clear();
                return zLIZ;
            }
        };
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity.ActivityResultService
    public void unregisterActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.list.contains(handler)) {
            this.list.remove(handler);
        }
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity.ActivityResultService
    public void registerActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C0J2A unityAbility = ((IUnityGameAbilityService) this.a.getService(IUnityGameAbilityService.class)).getUnityAbility();
        if (unityAbility != null) {
            unityAbility.setActivityResultHandler(this.b);
        }
        if (!this.list.contains(handler)) {
            this.list.add(handler);
        }
    }
}
