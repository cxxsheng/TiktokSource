package com.ss.android.ugc.aweme.sticker.types.mimoji;

import X.C0GDR;
import X.C0RQX;
import X.C0RQZ;
import X.C0RTW;
import X.C0RUG;
import X.C0RUH;
import X.C410370FwG;
import X.C539840Kzb;
import X.C700600RTj;
import X.C700730RTw;
import X.InterfaceC539850Kzc;
import X.InterfaceC700620RTl;
import Y.ACallableS403S0100000_16;
import bolts.Task;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.download.ResourceDownloadManager;
import com.ss.android.ugc.aweme.sticker.types.mimoji.PersonalEffectUpdateHelper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PersonalEffectUpdateHelper implements C0RTW {
    public static boolean LIZIZ;
    public static final PersonalEffectUpdateHelper LIZ = new PersonalEffectUpdateHelper();
    public static final ArrayList<Integer> LIZJ = new ArrayList<>();

    @Override // X.C0RTW
    public final void reset() {
        LIZIZ = false;
        LIZJ.clear();
    }

    public static boolean LIZJ(List effectList) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        if (LIZJ.size() == effectList.size()) {
            return true;
        }
        return false;
    }

    @Override // X.C0RTW
    public final void LIZ(C0GDR c0gdr, final String id, final StickerWrapper stickerWrapper, final int i, final List<StickerWrapper> wrapperList, final InterfaceC700620RTl interfaceC700620RTl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wrapperList, "wrapperList");
        if (stickerWrapper != null && c0gdr != null && stickerWrapper.a != null) {
            final String dir = C700600RTj.LIZ.LJI(id);
            Intrinsics.checkNotNullParameter(dir, "dir");
            File file = new File(dir);
            if (!file.exists()) {
                file.mkdirs();
            }
            c0gdr.LJFF(stickerWrapper.a.getExtra(), new IFetchResourceListener() { // from class: X.0RTh
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    int i2 = i;
                    if (i2 == 0) {
                        PersonalEffectUpdateHelper.LIZIZ = true;
                    }
                    PersonalEffectUpdateHelper.LIZJ.add(Integer.valueOf(i2));
                    if (PersonalEffectUpdateHelper.LIZIZ) {
                        PersonalEffectUpdateHelper personalEffectUpdateHelper = PersonalEffectUpdateHelper.LIZ;
                        if (PersonalEffectUpdateHelper.LIZJ(wrapperList)) {
                            InterfaceC700620RTl interfaceC700620RTl2 = interfaceC700620RTl;
                            if (interfaceC700620RTl2 != null) {
                                interfaceC700620RTl2.LIZIZ(e);
                            }
                            personalEffectUpdateHelper.reset();
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.ResourceListModel r12) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 336
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C700580RTh.onSuccess(java.lang.Object):void");
                }
            });
            return;
        }
        interfaceC700620RTl.LIZIZ(new ExceptionResult(-1));
    }

    @Override // X.C0RTW
    public final void LIZIZ(final String id, final Effect effect, final List<StickerWrapper> wrapperList, final int i, final ResourceListModel resourceListModel, final InterfaceC700620RTl interfaceC700620RTl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wrapperList, "wrapperList");
        if (C410370FwG.LIZ(wrapperList)) {
            LIZIZ = true;
            if (interfaceC700620RTl != null) {
                interfaceC700620RTl.LIZLLL(id, wrapperList, null, null);
                return;
            }
            return;
        }
        C700600RTj c700600RTj = C700600RTj.LIZ;
        final String dir = c700600RTj.LJI(id);
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir);
        if (!file.exists()) {
            file.mkdirs();
        }
        final List<C0RQZ> task = C0RQX.LIZIZ(dir, resourceListModel);
        ResourceDownloadManager resourceDownloadManager = new ResourceDownloadManager(new C700730RTw(c700600RTj, (PersonalEffectUpdateHelper$startDownloadPersonalEffect$execTask$1) new Function4<String, String, Function1<? super String, ? extends Unit>, Function2<? super String, ? super Exception, ? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.mimoji.PersonalEffectUpdateHelper$startDownloadPersonalEffect$execTask$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Function1<? super String, ? extends Unit> function1, Function2<? super String, ? super Exception, ? extends Unit> function2) {
                String downloadUrl = str;
                String downloadPath = str2;
                final Function1<? super String, ? extends Unit> onSuccess = function1;
                final Function2<? super String, ? super Exception, ? extends Unit> onFailed = function2;
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                Intrinsics.checkNotNullParameter(downloadPath, "downloadPath");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                C539840Kzb.LIZ(downloadUrl, downloadPath, new InterfaceC539850Kzc() { // from class: X.0FuK
                    @Override // X.InterfaceC539850Kzc
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC539850Kzc
                    public final void onDownloadSuccess(String str3) {
                        onSuccess.invoke(str3);
                    }

                    @Override // X.InterfaceC539850Kzc
                    public final void LIZ(Exception exc, String str3) {
                        onFailed.invoke(str3, exc);
                    }
                });
                return Unit.INSTANCE;
            }
        }), new C0RUH<C0RQZ, Void>() { // from class: X.0RTi
            @Override // X.C0RUH
            public final void onSuccess() throws Throwable {
                String effectId;
                String id2;
                String iconUri;
                String param;
                C700600RTj c700600RTj2 = C700600RTj.LIZ;
                Effect effect2 = effect;
                ResourceListModel resourceListModel2 = resourceListModel;
                List<C0RQZ> resourceList = task;
                Intrinsics.checkNotNull(resourceList);
                Intrinsics.checkNotNullParameter(resourceList, "resourceList");
                List<String> urlPrefix = null;
                Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                String str = "";
                if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                    effectId = "";
                }
                effect3.setEffectId(effectId);
                if (effect2 == null || (id2 = effect2.getId()) == null) {
                    id2 = "";
                }
                effect3.setId(id2);
                if (resourceListModel2 != null && (param = resourceListModel2.getParam()) != null) {
                    str = param;
                }
                effect3.setExtra(str);
                UrlModel urlModel = new UrlModel(new ArrayList(), null, null, null);
                if (resourceListModel2 != null) {
                    iconUri = resourceListModel2.getIconUri();
                    urlPrefix = resourceListModel2.getUrlPrefix();
                } else {
                    iconUri = null;
                }
                List<String> listLJFF = C0RQX.LJFF(iconUri, urlPrefix);
                Intrinsics.checkNotNullExpressionValue(listLJFF, "getUrl(...)");
                urlModel.setUrlList(listLJFF);
                effect3.setIconUrl(urlModel);
                effect3.setComposerPath(C700600RTj.LJIIJ(resourceList));
                String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), resourceListModel2);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                effect3.setResourceId(json);
                StickerWrapper stickerWrapper = new StickerWrapper(null, 1, effect3);
                int i2 = i;
                if (i2 >= 0) {
                    c700600RTj2.LIZLLL(i2, stickerWrapper, wrapperList, dir);
                }
                c700600RTj2.LJIIIIZZ(id, dir, wrapperList, stickerWrapper);
                PersonalEffectUpdateHelper personalEffectUpdateHelper = PersonalEffectUpdateHelper.LIZ;
                PersonalEffectUpdateHelper.LIZIZ = true;
                if (PersonalEffectUpdateHelper.LIZJ(wrapperList) || i > 0) {
                    InterfaceC700620RTl interfaceC700620RTl2 = interfaceC700620RTl;
                    if (interfaceC700620RTl2 != null) {
                        interfaceC700620RTl2.LIZLLL(id, wrapperList, stickerWrapper, null);
                    }
                    personalEffectUpdateHelper.reset();
                }
                C700610RTk.LIZ.LIZJ(id, effect3, "update", Integer.valueOf(i));
            }

            @Override // X.C0RUH
            public final void LIZ(C0RQZ c0rqz, Integer num, String str, Exception exc) {
                C0RQZ param = c0rqz;
                Intrinsics.checkNotNullParameter(param, "param");
                C700610RTk c700610RTk = C700610RTk.LIZ;
                c700610RTk.LIZ(id, effect, "update", Integer.valueOf(i), num, str);
                c700610RTk.LIZIZ(param, num, str);
                PersonalEffectUpdateHelper personalEffectUpdateHelper = PersonalEffectUpdateHelper.LIZ;
                PersonalEffectUpdateHelper.LIZIZ = true;
                if (PersonalEffectUpdateHelper.LIZJ(wrapperList) || i > 0) {
                    InterfaceC700620RTl interfaceC700620RTl2 = interfaceC700620RTl;
                    if (interfaceC700620RTl2 != null) {
                        interfaceC700620RTl2.LIZLLL(id, wrapperList, null, exc);
                    }
                    personalEffectUpdateHelper.reset();
                }
            }
        }, new C0RUG<C0RQZ, Void>() { // from class: X.0RTg
            @Override // X.C0RUG, X.C0RUC
            public final void LIZ(C0RUD<C0RQZ, Void> task2) throws Exception {
                Intrinsics.checkNotNullParameter(task2, "task");
                C700610RTk.LIZ.LIZLLL(task2.LIZ);
                C700600RTj c700600RTj2 = C700600RTj.LIZ;
                if (c700600RTj2.LJII(task2.LIZ)) {
                    return;
                }
                c700600RTj2.LJ(task2.LIZ);
            }
        });
        Intrinsics.checkNotNull(task);
        Intrinsics.checkNotNullParameter(task, "task");
        ((LinkedList) resourceDownloadManager.LIZLLL).addAll(task);
        Task.callInBackground(new ACallableS403S0100000_16(resourceDownloadManager, 16));
    }
}
