package com.ss.android.ugc.aweme.external.ability;

import X.AbstractC524520Kat;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C420420GTt;
import X.C429380Glp;
import X.C430240GnD;
import X.C542990LBe;
import X.InterfaceC497690JWy;
import X.InterfaceC501660Jf7;
import X.InterfaceC765020Tsv;
import Y.AActionS576S0100000_12;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IPageToCheckKt {
    public static final void LIZLLL(Context context, InternalCheckErrResult err) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(err, "err");
        switch (C542990LBe.LIZ[err.ordinal()]) {
            case 1:
                string = context.getResources().getString(R.string.__res_0x7f11134d, Integer.valueOf(MediaImportLimitHelper.LIZLLL), Integer.valueOf(MediaImportLimitHelper.LIZJ));
                break;
            case 2:
                string = context.getResources().getString(R.string.__res_0x7f11134b);
                break;
            case 3:
                string = context.getResources().getString(R.string.__res_0x7f11134c);
                break;
            case 4:
                string = context.getResources().getString(R.string.__res_0x7f11134e);
                break;
            case 5:
                string = context.getResources().getString(R.string.__res_0x7f11134f);
                break;
            case 6:
                string = context.getResources().getString(R.string.__res_0x7f111351, Long.valueOf(MediaImportLimitHelper.LJI / 60000));
                break;
            default:
                string = context.getResources().getString(R.string.__res_0x7f111350);
                break;
        }
        Intrinsics.checkNotNull(string);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS188S1100000_12(context, string, 3));
    }

    public static final void LIZIZ(final int i, final Context context, AbstractC524520Kat listener, final List paths, final boolean z, boolean z2) {
        final LocalVideoLegalChecker localVideoLegalChecker;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!z2) {
            listener.LIZIZ();
            return;
        }
        if (i != 1 && i != 3) {
            localVideoLegalChecker = new LocalVideoLegalChecker(context);
        } else {
            localVideoLegalChecker = null;
        }
        Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.external.ability.IPageToCheckKt$checkMediaAndTryGoToNext$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> emitter) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<String> list = paths;
                boolean z3 = z;
                Context context2 = context;
                for (String str : list) {
                    if (emitter.isDisposed()) {
                        return;
                    }
                    if (!FileUtils.LIZJ(str)) {
                        if (z3) {
                            IPageToCheckKt.LIZLLL(context2, InternalCheckErrResult.FILE_NOT_EXIST);
                        }
                        emitter.onError(new CheckException(InternalCheckErrResult.FILE_NOT_EXIST));
                        return;
                    } else if (C429380Glp.LIZIZ(C429380Glp.LIZ, str)) {
                        arrayList2.add(str);
                    } else {
                        arrayList.add(str);
                    }
                }
                int size = arrayList2.size();
                int i2 = i;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                                    return;
                                } else if (paths.size() <= 1 || size == 0 || size == paths.size()) {
                                    emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                                    return;
                                }
                            } else if (paths.size() <= 1 || size > 0) {
                                emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                                return;
                            }
                        } else if (size != paths.size() || size <= 1) {
                            emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                            return;
                        }
                    } else if (paths.size() != 1 || size != 0) {
                        emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                        return;
                    }
                } else if (paths.size() != 1 || size != 1) {
                    emitter.onError(new CheckException(InternalCheckErrResult.MEDIA_TYPE_MISMATCH));
                    return;
                }
                boolean z4 = z;
                Context context3 = context;
                Iterator it = arrayList2.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    String fileLocalUriPath = (String) it.next();
                    if (emitter.isDisposed()) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    FileAdapterUtils.LIZLLL(fileLocalUriPath, options);
                    int i4 = options.outWidth;
                    int i5 = options.outHeight;
                    if (i4 * i5 > 0) {
                        if (MediaImportLimitHelper.LJ) {
                            float f = i4;
                            float f2 = i5;
                            float f3 = MediaImportLimitHelper.LIZIZ;
                            if (f > f2 * f3 || f2 > f * f3) {
                            }
                        }
                        emitter.onNext(Boolean.TRUE);
                        i3 += 3000;
                    }
                    if (z4) {
                        IPageToCheckKt.LIZLLL(context3, InternalCheckErrResult.IMAGE_IMPORT_ILLEGAL);
                    }
                    emitter.onError(new CheckException(InternalCheckErrResult.IMAGE_IMPORT_ILLEGAL));
                    return;
                }
                InterfaceC501660Jf7 interfaceC501660Jf7 = localVideoLegalChecker;
                boolean z5 = z;
                Context context4 = context;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (emitter.isDisposed()) {
                        return;
                    }
                    MediaModel mediaModel = new MediaModel(-1L);
                    mediaModel.setFileLocalUriPath(str2);
                    VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str2);
                    if (videoFileInfo != null) {
                        i3 += videoFileInfo.duration;
                        mediaModel.setWidth(videoFileInfo.width);
                        mediaModel.setHeight(videoFileInfo.height);
                        mediaModel.setDuration(videoFileInfo.duration);
                        mediaModel.setMimeType(FileAdapterUtils.LJIIJJI(mediaModel.getFileLocalUriPath()));
                    }
                    Intrinsics.checkNotNull(interfaceC501660Jf7);
                    interfaceC501660Jf7.LIZIZ(mediaModel, MediaImportLimitHelper.LJFF, MediaImportLimitHelper.LJI, true, null, new ALambdaS896S0100000_12((ObservableEmitter) emitter, (ObservableEmitter<ShelfCardInfo>) 277), new ALambdaS41S0210000_12((ObservableEmitter) emitter, (ObservableEmitter<Boolean>) z5, (boolean) context4, (Context) 7));
                }
                if (i3 > MediaImportLimitHelper.LJI) {
                    if (!emitter.isDisposed()) {
                        if (z) {
                            IPageToCheckKt.LIZLLL(context, InternalCheckErrResult.VIDEO_IMPORT_ILLEGAL);
                        }
                        emitter.onError(new CheckException(InternalCheckErrResult.VIDEO_IMPORT_ILLEGAL));
                        return;
                    }
                    return;
                }
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onNext(Boolean.TRUE);
            }
        }).take(paths.size() + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(249), 31), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(listener, 278), 31), new AActionS576S0100000_12(listener, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(final int r6, final android.content.Context r7, final X.AbstractC524520Kat r8, final java.util.List r9, final boolean r10, final boolean r11) throws android.content.res.Resources.NotFoundException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "paths"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 3
            r1 = 1
            r5 = 0
            if (r6 == r1) goto L36
            r0 = 2
            if (r6 == r0) goto L33
            if (r6 == r3) goto L36
            r0 = 4
            if (r6 == r0) goto L33
            r0 = 1
        L1d:
            java.util.List r4 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIJJ(r7, r1, r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r1 < r0) goto L38
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L38
            LIZIZ(r6, r7, r8, r9, r10, r11)
            return
        L33:
            r0 = 1
            r1 = 0
            goto L1d
        L36:
            r0 = 0
            goto L1d
        L38:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L42
            LIZIZ(r6, r7, r8, r9, r10, r11)
            return
        L42:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 != 0) goto L53
            if (r10 == 0) goto L4d
            com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult r0 = com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult.NO_STORAGE_PERMISSION
            LIZLLL(r7, r0)
        L4d:
            com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult r0 = com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult.NO_STORAGE_PERMISSION
            r8.LIZ(r0)
            return
        L53:
            r2 = r7
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            android.app.FragmentManager r1 = r2.getFragmentManager()
            java.lang.String r0 = "permissions"
            android.app.Fragment r0 = r1.findFragmentByTag(r0)
            if (r0 == 0) goto L6f
            if (r10 == 0) goto L69
            com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult r0 = com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult.NO_STORAGE_PERMISSION
            LIZLLL(r7, r0)
        L69:
            com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult r0 = com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult.NO_STORAGE_PERMISSION
            r8.LIZ(r0)
            return
        L6f:
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.Object[] r0 = r4.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            X.0LBh r5 = new X.0LBh
            r5.<init>()
            com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJJI(r2, r0, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.ability.IPageToCheckKt.LIZJ(int, android.content.Context, X.0Kat, java.util.List, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(final boolean z, final Context context, final List paths, final int i, final AbstractC524520Kat listener, final boolean z2, final boolean z3) throws Resources.NotFoundException {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.IPageToCheckKt$checkFirstBeforeGoNext$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                    if (z2) {
                        IPageToCheckKt.LIZJ(i, context, listener, paths, z, z3);
                    } else {
                        IPageToCheckKt.LIZIZ(i, context, listener, paths, z, z3);
                    }
                    return Unit.INSTANCE;
                }
            };
            CreativeLoginDSLKt.LIZIZ(CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, (String) null, (String) null, 14)), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.IPageToCheckKt$tryLoginAndGoToNext$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                    if (C2317371Fga.LJIJI.isTeenModeOn()) {
                        if (z) {
                            IPageToCheckKt.LIZLLL(context, InternalCheckErrResult.TEENAGER_MODE);
                        }
                        listener.LIZ(InternalCheckErrResult.TEENAGER_MODE);
                    } else {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
            }), new ALambdaS843S0100000_12(listener, 85));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            if (C2317371Fga.LJIJI.isTeenModeOn()) {
                if (z) {
                    LIZLLL(context, InternalCheckErrResult.TEENAGER_MODE);
                }
                listener.LIZ(InternalCheckErrResult.TEENAGER_MODE);
                return;
            } else {
                if (z2) {
                    LIZJ(i, context, listener, paths, z, z3);
                } else {
                    LIZIZ(i, context, listener, paths, z, z3);
                }
                t3 = Unit.INSTANCE;
            }
        }
        c420420GTt.LIZIZ = t3;
    }
}
