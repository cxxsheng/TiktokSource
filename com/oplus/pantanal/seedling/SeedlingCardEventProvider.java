package com.oplus.pantanal.seedling;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.CardCreateErrorBean;
import com.oplus.pantanal.seedling.util.Logger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes14.dex */
public abstract class SeedlingCardEventProvider extends ContentProvider {
    public static final a Companion = new a();

    public static final class a {
    }

    @DebugMetadata(c = "com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1", f = "SeedlingCardEventProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ SeedlingCardEventProvider c;
        public final /* synthetic */ Bundle d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, SeedlingCardEventProvider seedlingCardEventProvider, Bundle bundle, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = str;
            this.c = seedlingCardEventProvider;
            this.d = bundle;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objCreateFailure;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.b;
            SeedlingCardEventProvider seedlingCardEventProvider = this.c;
            Bundle bundle = this.d;
            try {
                if (Intrinsics.areEqual(str, "cardException")) {
                    seedlingCardEventProvider.cardException(bundle);
                } else if (Intrinsics.areEqual(str, "serviceClose")) {
                    seedlingCardEventProvider.serviceClose(bundle);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e("SeedlingCardEventProvider", Intrinsics.stringPlus("call error, msg: ", thM1869exceptionOrNullimpl.getMessage()));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public Bundle com_oplus_pantanal_seedling_SeedlingCardEventProvider__call$___twin___(String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(method, "method");
        Context context = getContext();
        if (context != null && context.checkCallingPermission("com.oplus.permission.safe.ASSISTANT") == 0) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call method ");
            sb.append(method);
            sb.append(", arg ");
            sb.append((Object) str);
            sb.append(", extras ");
            sb.append(bundle);
            logger.i("SeedlingCardEventProvider", StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new b(method, this, bundle, null), 3, null);
        } else {
            Logger.INSTANCE.i("SeedlingCardEventProvider", "permission denial missing assistant permission");
        }
        return super.call(method, str, bundle);
    }

    public int com_oplus_pantanal_seedling_SeedlingCardEventProvider__delete$___twin___(Uri p0, String str, String[] strArr) throws RemoteException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        throw new RemoteException("Permission denied: not allowed to call delete");
    }

    public String com_oplus_pantanal_seedling_SeedlingCardEventProvider__getType$___twin___(Uri p0) throws RemoteException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        throw new RemoteException("Permission denied: not allowed to call getType");
    }

    public Uri com_oplus_pantanal_seedling_SeedlingCardEventProvider__insert$___twin___(Uri uri, ContentValues contentValues) throws RemoteException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new RemoteException("Permission denied: not allowed to call insert");
    }

    public Cursor com_oplus_pantanal_seedling_SeedlingCardEventProvider__query$___twin___(Uri p0, String[] strArr, String str, String[] strArr2, String str2) throws RemoteException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        throw new RemoteException("Permission denied: not allowed to call query");
    }

    public int com_oplus_pantanal_seedling_SeedlingCardEventProvider__update$___twin___(Uri p0, ContentValues contentValues, String str, String[] strArr) throws RemoteException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        throw new RemoteException("Permission denied: not allowed to call update");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    public abstract void onCardCreateErrorInfo(CardCreateErrorBean cardCreateErrorBean);

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    public abstract void onServiceClose(String str, String str2);

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    public final void serviceClose(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("serviceId");
            String string2 = bundle.getString(MiPushCommandMessage.KEY_REASON);
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceId ");
            sb.append((Object) string);
            sb.append(", reason ");
            sb.append((Object) string2);
            logger.i("SeedlingCardEventProvider", StringBuilderCache.release(sb));
            onServiceClose(string, string2);
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public final void cardException(Bundle bundle) {
        if (bundle != null) {
            int i = bundle.getInt("entranceType");
            String string = bundle.getString("entranceName");
            int i2 = bundle.getInt("errorCode");
            String string2 = bundle.getString("errorMsg");
            String string3 = bundle.getString("serviceId");
            long j = bundle.getLong("instanceId");
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorCode ");
            sb.append(i2);
            sb.append(", errorMsg ");
            sb.append((Object) string2);
            sb.append(", entranceType ");
            sb.append(i);
            sb.append(", entranceName ");
            sb.append((Object) string);
            sb.append(", serviceId ");
            sb.append((Object) string3);
            sb.append(", instanceId ");
            sb.append(j);
            logger.i("SeedlingCardEventProvider", StringBuilderCache.release(sb));
            onCardCreateErrorInfo(new CardCreateErrorBean(j, string3, i, string, i2, string2, null));
        }
    }

    public static String com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(SeedlingCardEventProvider seedlingCardEventProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__getType$___twin___(uri);
    }

    public static Uri com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(SeedlingCardEventProvider seedlingCardEventProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__insert$___twin___(uri, contentValues);
    }

    public static Bundle com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(SeedlingCardEventProvider seedlingCardEventProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(SeedlingCardEventProvider seedlingCardEventProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(SeedlingCardEventProvider seedlingCardEventProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_oplus_pantanal_seedling_SeedlingCardEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(SeedlingCardEventProvider seedlingCardEventProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, seedlingCardEventProvider.getClass().getCanonicalName());
        return seedlingCardEventProvider.com_oplus_pantanal_seedling_SeedlingCardEventProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
