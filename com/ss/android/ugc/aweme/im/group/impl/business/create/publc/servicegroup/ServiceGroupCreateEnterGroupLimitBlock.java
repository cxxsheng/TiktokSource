package com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup;

import X.C0K1U;
import X.C1832810xga;
import X.C1832920xgl;
import X.C1854550yFe;
import X.C394640FSp;
import X.InterfaceC390600FDb;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateSettingBlock;
import com.ss.android.ugc.aweme.im.service.model.MenuItem;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ServiceGroupCreateEnterGroupLimitBlock extends PublicGroupCreateSettingBlock implements InterfaceC390600FDb {
    public final C1832810xga A;
    public final String B;
    public final Lazy C;
    public final MutableLiveData<Set<MenuItem>> D;
    public DuxTextView E;
    public final MutableLiveData<String> F;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateSettingBlock, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return new Pair<>(ServiceGroupCreateEnterGroupLimitBlock.class, this);
    }

    public final C1832920xgl LJJJ() {
        return (C1832920xgl) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String str = this.f3733t;
        if (str == null) {
            str = "";
        }
        C1854550yFe.LJLLILLLL(str);
        this.A.LJJJIL(new ALambdaS867S0100000_36(this, 313));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        Object objLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        super.LJJIIZI();
        C394640FSp c394640FSp = this.A.d;
        if (c394640FSp != null) {
            objLIZ = c394640FSp.LIZ(ServiceGroupCreateChooseMemberLimitBlock.class);
        } else {
            objLIZ = null;
        }
        ServiceGroupCreateChooseMemberLimitBlock serviceGroupCreateChooseMemberLimitBlock = (ServiceGroupCreateChooseMemberLimitBlock) objLIZ;
        if (serviceGroupCreateChooseMemberLimitBlock != null && (mutableLiveData = serviceGroupCreateChooseMemberLimitBlock.F) != null) {
            mutableLiveData.observe(this, new C0K1U(new ALambdaS920S0100000_36(this, 174)));
        }
        LJJJ().b.observe(this, new C0K1U(new ALambdaS920S0100000_36(this, 175)));
        LJJJ().Yk1(0, 0L, this.B);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r9 = this;
            super.onCreate()
            android.view.View r5 = r9.LJIILJJIL()
            X.0xfd r0 = r9.LJIILLIIL()
            java.lang.String r8 = r0.LIZLLL()
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0xgL[] r4 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r4.length
            r7 = 0
            r2 = 0
        L1d:
            r6 = 0
            if (r2 >= r3) goto L6f
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L6c
            X.0xgJ r0 = r1.LJ()
            if (r0 == 0) goto L6f
            X.0b4t r0 = r0.LIZ()
            if (r0 == 0) goto L6f
        L38:
            r6 = r0
        L39:
            r0 = 2131406285(0x7f0aadcd, float:1.8433589E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L4f
            if (r6 == 0) goto L5b
            java.lang.String r1 = r6.LIZIZ()
            if (r1 == 0) goto L5b
        L4c:
            r2.setText(r1)
        L4f:
            r0 = 2131392502(0x7f0a77f6, float:1.8405634E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
            r9.E = r0
            return
        L5b:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837185(0x7f114101, float:1.9307558E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L4c
        L6c:
            int r2 = r2 + 1
            goto L1d
        L6f:
            X.0xgL[] r4 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r4.length
        L74:
            if (r7 >= r3) goto L90
            r2 = r4[r7]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9d
            X.0xgJ r0 = r2.LJ()
            if (r0 == 0) goto L90
            X.0b4t r0 = r0.LIZ()
            if (r0 != 0) goto L38
        L90:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgJ r0 = r0.LJ()
            if (r0 == 0) goto L39
            X.0b4t r6 = r0.LIZ()
            goto L39
        L9d:
            int r7 = r7 + 1
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateEnterGroupLimitBlock.onCreate():void");
    }

    public ServiceGroupCreateEnterGroupLimitBlock(C1832810xga rootBlock) {
        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
        this.A = rootBlock;
        this.B = "1900";
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 314));
        this.D = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
    }
}
