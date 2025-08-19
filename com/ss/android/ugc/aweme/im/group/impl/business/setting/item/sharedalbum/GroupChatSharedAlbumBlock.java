package com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C0FS0;
import X.C0LTB;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C555390Lja;
import X.C555400Ljb;
import X.C556930Lm4;
import X.C561120Lsp;
import X.C817760Vvn;
import X.InterfaceC559030LpS;
import Y.ACListenerS45S0100000_8;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.vivo.push.BuildConfig;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public class GroupChatSharedAlbumBlock extends AbstractC1755130vfI<GroupChatSharedAlbumBlock> {
    public final Lazy A;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public C555390Lja y;
    public int z;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f9;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        List<C556930Lm4> listLJFF;
        MutableLiveData mutableLiveData;
        LJJIJL();
        GroupChatSharedAlbumBlockVM groupChatSharedAlbumBlockVM = (GroupChatSharedAlbumBlockVM) this.A.getValue();
        if (groupChatSharedAlbumBlockVM != null && (mutableLiveData = groupChatSharedAlbumBlockVM.d) != null) {
            mutableLiveData.observe(this, new C0FS0(new ALambdaS897S0100000_13(this, 467)));
        }
        GroupChatSharedAlbumBlockVM groupChatSharedAlbumBlockVM2 = (GroupChatSharedAlbumBlockVM) this.A.getValue();
        if (groupChatSharedAlbumBlockVM2 != null) {
            String convId = this.f3733t;
            int i = this.z;
            Intrinsics.checkNotNullParameter(convId, "convId");
            EventBusWrapper.register(groupChatSharedAlbumBlockVM2);
            groupChatSharedAlbumBlockVM2.a = convId;
            groupChatSharedAlbumBlockVM2.b = i;
            SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader = SharedAlbumEntrancePreloader.LIZ;
            C0LTB c0ltb = (C0LTB) ((ConcurrentHashMap) SharedAlbumEntrancePreloader.LIZIZ.getValue()).get(convId);
            if (c0ltb != null) {
                listLJFF = c0ltb.LJFF();
            } else {
                listLJFF = null;
            }
            groupChatSharedAlbumBlockVM2.Yk1(listLJFF);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(groupChatSharedAlbumBlockVM2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupChatSharedAlbumBlockVM$loadNetwork$1(groupChatSharedAlbumBlockVM2, null), 2, null);
        }
    }

    public void LJJIJL() {
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        } else {
            Object value2 = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(C817760Vvn.LJFF(R.string.__res_0x7f1140e0));
        }
        SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader = SharedAlbumEntrancePreloader.LIZ;
        this.z = SharedAlbumEntrancePreloader.LIZ();
        int screenWidth = (UIUtils.getScreenWidth(PlatformAbility.LIZIZ.getApplication().getApplicationContext()) - UExKt.LIZIZ(32)) - UExKt.LIZIZ(32);
        int iLIZIZ = UExKt.LIZIZ(8);
        int i = this.z;
        int i2 = (screenWidth - (iLIZIZ * (i - 1))) / i;
        Object value3 = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) value3;
        ViewExtensionsKt.makeGone(recyclerView);
        C555400Ljb c555400Ljb = new C555400Ljb();
        c555400Ljb.LIZ = i2;
        c555400Ljb.LIZIZ = i2;
        this.y = new C555390Lja(c555400Ljb);
        recyclerView.setLayoutManager(new GridLayoutManager(LJIILJJIL().getContext(), this.z));
        recyclerView.setAdapter(this.y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 34));
        String str = this.f3733t;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        C1866710yZG.LJFF("show_photo_album_entrance", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatSharedAlbumBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 507));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 505));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, BuildConfig.VERSION_CODE));
        this.z = 4;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 506));
    }
}
