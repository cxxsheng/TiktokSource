package com.bytedance.im.core.internal.db.base;

import X.InterfaceC20443614sJ;
import com.bytedance.im.core.dependency.IDaoProxyImplClassService;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.dependency.dao.IIMShareMergeListDao;
import com.bytedance.im.core.internal.db.IMConversationCoreExtDao;
import com.bytedance.im.core.internal.db.IMConversationSettingExtDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.search.split.FtsSplitSearchGroupDao;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class SingleDaoProvider extends MultiInstanceBaseObject {
    public final Lazy a;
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
    public final Lazy f7842m;
    public final Lazy n;
    public final Lazy o;

    public final IMConversationCoreExtDao g3() {
        return (IMConversationCoreExtDao) getInstance(IMConversationCoreExtDao.class);
    }

    public final IMConversationSettingExtDao h3() {
        return (IMConversationSettingExtDao) getInstance(IMConversationSettingExtDao.class);
    }

    public final IDaoProxyImplClassService i3() {
        return this.imSdkContext.LIZ.LJ();
    }

    public final IIMAttachmentDao j3() {
        return (IIMAttachmentDao) this.a.getValue();
    }

    public final IIMConversationCoreDao k3() {
        return (IIMConversationCoreDao) this.b.getValue();
    }

    public final IIMConversationDao l3() {
        return (IIMConversationDao) this.c.getValue();
    }

    public final IIMConversationKvDao m3() {
        return (IIMConversationKvDao) this.e.getValue();
    }

    public final IIMConversationMemberDao n3() {
        return (IIMConversationMemberDao) this.f.getValue();
    }

    public final IIMConversationMemberReadDao o3() {
        return (IIMConversationMemberReadDao) this.g.getValue();
    }

    public final IIMConversationSettingDao p3() {
        return (IIMConversationSettingDao) this.h.getValue();
    }

    public final InterfaceC20443614sJ q3() {
        return (InterfaceC20443614sJ) this.n.getValue();
    }

    public final IIMMentionDao r3() {
        return (IIMMentionDao) this.i.getValue();
    }

    public final IIMMsgDao s3() {
        return (IIMMsgDao) this.j.getValue();
    }

    public final IIMMsgKvDao t3() {
        return (IIMMsgKvDao) this.k.getValue();
    }

    public final IIMMsgPropertyDao u3() {
        return (IIMMsgPropertyDao) this.l.getValue();
    }

    public final IIMShareMergeListDao v3() {
        return (IIMShareMergeListDao) this.f7842m.getValue();
    }

    public final FtsSplitSearchGroupDao w3() {
        return (FtsSplitSearchGroupDao) getInstance(FtsSplitSearchGroupDao.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDaoProvider(IMSdkContext sdkContext) {
        super(sdkContext);
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 47));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 48));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 49));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 54));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 50));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 51));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 52));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 53));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 56));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 60));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 57));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 58));
        this.f7842m = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 59));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 55));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 46));
    }
}
