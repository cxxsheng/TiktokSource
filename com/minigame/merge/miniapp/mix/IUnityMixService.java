package com.minigame.merge.miniapp.mix;

import X.C0J2A;
import X.C484670Iso;
import X.InterfaceC485590IuI;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IUnityMixService extends ContextService<C484670Iso> {
    public abstract boolean consumerBackPress();

    public abstract C0J2A createUnityGameAbility(MiniAppFileDao miniAppFileDao, LaunchData launchData, SchemaInfo schemaInfo, InterfaceC485590IuI interfaceC485590IuI, Function1<? super TimeMeter, Unit> function1, Function2<? super Throwable, ? super TimeMeter, Unit> function2, Function1<? super Integer, Unit> function12);

    public abstract void enterBackground(FragmentActivity fragmentActivity);

    public abstract void enterForeground(FragmentActivity fragmentActivity);

    public abstract String getInnerTokenWithParam();

    public abstract void registerNativeSCConfig(JsScopedContext jsScopedContext, MetaInfo metaInfo);

    public abstract void registerUnityService(C0J2A c0j2a, Function0<Unit> function0);

    public abstract Chain<Event> requirePlugin();

    public abstract void setIsNewUser(boolean z);

    public abstract boolean startActivity(Intent intent);

    public abstract void updateEngineStatus(C0J2A c0j2a, boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IUnityMixService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
