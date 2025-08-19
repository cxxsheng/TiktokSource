package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import X.C20448014t1;
import X.C20448114t2;
import X.C20449114tC;
import X.C20449314tE;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class AbsDaoProvider extends AbstractMultiInstanceObject {
    public final IIMSdkClientInternal a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8341m;
    public final Lazy n;
    public final Lazy o;

    public final IIMAttachmentDao g3() {
        return (IMAttachmentDao) this.c.getValue();
    }

    public final IIMConversationCoreDao h3() {
        return (C20448114t2) this.g.getValue();
    }

    public final IIMConversationKvDao i3() {
        return (C20449314tE) this.o.getValue();
    }

    public final IIMConversationMemberDao j3() {
        return (IMConversationMemberDao) this.k.getValue();
    }

    public final IIMConversationSettingDao k3() {
        return (C20448014t1) this.h.getValue();
    }

    public final IIMConversationSubInfoDao l3() {
        return (IMConversationSubInfoDao) this.i.getValue();
    }

    public final IIMConversationUnreadCountDao m3() {
        return (IMConversationUnreadCountDao) this.j.getValue();
    }

    public final IIMMentionDao n3() {
        return (C20449114tC) this.l.getValue();
    }

    public final IIMMsgDao o3() {
        return (IMMsgDao) this.f8341m.getValue();
    }

    public final IIMMsgKvDao p3() {
        return (IMMsgKvDao) this.f.getValue();
    }

    public final IIMMsgPropertyDao q3() {
        return (IMMsgPropertyDao) this.e.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDaoProvider(IIMSdkClientInternal sdkContext) {
        super(sdkContext);
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
        this.a = sdkContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 145));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 152));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 156));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 155));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 146));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 149));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 150));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 158));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 151));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 153));
        this.f8341m = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 154));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 157));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 148));
    }
}
