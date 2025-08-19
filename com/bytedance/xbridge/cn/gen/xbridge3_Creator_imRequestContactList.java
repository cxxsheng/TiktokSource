package com.bytedance.xbridge.cn.gen;

import X.AbstractC1848640y67;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_imRequestContactList {
    public static IDLXBridgeMethod create() {
        return new AbstractC1848640y67() { // from class: X.0y64
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1848620y65 params = (InterfaceC1848620y65) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final int iIntValue = params.getScene().intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("thread: ");
                sb.append(ThreadMethodProxy.currentThread());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                Observable.create(new ObservableOnSubscribe() { // from class: X.0y0P
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<IMContact>> emitter) {
                        List<IMContact> listEmptyList;
                        IMUser iMUser;
                        String uid;
                        IMUser iMUser2;
                        String uid2;
                        IMUser iMUser3;
                        String uid3;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("thread2: ");
                        sb2.append(ThreadMethodProxy.currentThread());
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                        if (iIntValue == 1) {
                            getClass();
                            ContactSelectHelper.LIZ.getClass();
                            RelationFilterParams relationFilterParams = ContactSelectHelper.LIZIZ;
                            ArrayList arrayList = new ArrayList();
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            C1845300y0j c1845300y0j = new C1845300y0j("recentLoader");
                            c1845300y0j.LIZ.LJIIJJI = true;
                            c1845300y0j.LIZIZ(new ALambdaS920S0100000_36(relationFilterParams, 230));
                            c1845300y0j.LIZ(new ALambdaS920S0100000_36(relationFilterParams, 231));
                            List<IMContact> listLJFF = c1845300y0j.LIZ.LJFF();
                            ArrayList arrayList2 = new ArrayList();
                            for (T t2 : listLJFF) {
                                IMContact iMContact = (IMContact) t2;
                                if ((iMContact instanceof IMUser) && (uid3 = (iMUser3 = (IMUser) iMContact).getUid()) != null && uid3.length() != 0 && !CollectionsKt___CollectionsKt.contains(linkedHashSet, iMUser3.getUid())) {
                                    arrayList2.add(t2);
                                }
                            }
                            arrayList.addAll(arrayList2);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                String uid4 = ((IMUser) it.next()).getUid();
                                Intrinsics.checkNotNull(uid4);
                                arrayList3.add(uid4);
                            }
                            linkedHashSet.addAll(arrayList3);
                            C1845220y0b c1845220y0b = new C1845220y0b("mixedLoader", -1);
                            c1845220y0b.LIZ.LJIILL = true;
                            c1845220y0b.LIZIZ(AFLambdaS394S0000000_36.get$arr$(86));
                            c1845220y0b.LIZ(AFLambdaS394S0000000_36.get$arr$(87));
                            List<IMContact> listLJFF2 = c1845220y0b.LIZ.LJFF();
                            ArrayList arrayList4 = new ArrayList();
                            for (T t3 : listLJFF2) {
                                IMContact iMContact2 = (IMContact) t3;
                                if ((iMContact2 instanceof IMUser) && (uid2 = (iMUser2 = (IMUser) iMContact2).getUid()) != null && uid2.length() != 0 && !CollectionsKt___CollectionsKt.contains(linkedHashSet, iMUser2.getUid())) {
                                    arrayList4.add(t3);
                                }
                            }
                            arrayList.addAll(arrayList4);
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                            Iterator it2 = arrayList4.iterator();
                            while (it2.hasNext()) {
                                String uid5 = ((IMUser) it2.next()).getUid();
                                Intrinsics.checkNotNull(uid5);
                                arrayList5.add(uid5);
                            }
                            linkedHashSet.addAll(arrayList5);
                            C1845130y0S c1845130y0SLIZ = C1845370y0q.LIZ("followLoader");
                            c1845130y0SLIZ.LIZ.LJIIL = true;
                            String strLJIIJJI = C194974119t.LJIIJJI();
                            Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getFollowSql(...)");
                            c1845130y0SLIZ.LJII(strLJIIJJI);
                            c1845130y0SLIZ.LJI(C381270EqQ.LIZIZ());
                            c1845130y0SLIZ.LIZ(AFLambdaS394S0000000_36.get$arr$(85));
                            List<IMContact> listLJFF3 = c1845130y0SLIZ.LIZ.LJFF();
                            ArrayList arrayList6 = new ArrayList();
                            for (T t4 : listLJFF3) {
                                IMContact iMContact3 = (IMContact) t4;
                                if ((iMContact3 instanceof IMUser) && (uid = (iMUser = (IMUser) iMContact3).getUid()) != null && uid.length() != 0 && !CollectionsKt___CollectionsKt.contains(linkedHashSet, iMUser.getUid())) {
                                    arrayList6.add(t4);
                                }
                            }
                            arrayList.addAll(arrayList6);
                            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                            Iterator it3 = arrayList6.iterator();
                            while (it3.hasNext()) {
                                String uid6 = ((IMUser) it3.next()).getUid();
                                Intrinsics.checkNotNull(uid6);
                                arrayList7.add(uid6);
                            }
                            linkedHashSet.addAll(arrayList7);
                            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS356S0000000_4.get$arr$(367));
                            listEmptyList = arrayList;
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        emitter.onNext(listEmptyList);
                        emitter.onComplete();
                    }
                }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<List<? extends IMContact>>() { // from class: X.0y68
                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        IMLog.LIZJ("onComplete");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(List<? extends IMContact> list) {
                        String str;
                        List<String> urlList;
                        List<? extends IMContact> t2 = list;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C1848610y64 c1848610y64 = this.a;
                        int i = iIntValue;
                        CompletionBlock<InterfaceC1848660y69> completionBlock = callback;
                        c1848610y64.getClass();
                        if (i == 1) {
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1848660y69.class);
                            InterfaceC1848660y69 interfaceC1848660y69 = (InterfaceC1848660y69) xBaseModelCreateXModel;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(t2, 10));
                            for (IMContact iMContact : t2) {
                                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                                IMUser iMUser = (IMUser) iMContact;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("uid: ");
                                sb2.append(iMUser.getUid());
                                sb2.append(",secUid: ");
                                sb2.append(iMUser.getSecUid());
                                sb2.append(", name:");
                                sb2.append(iMUser.getNickname());
                                sb2.append('\n');
                                IMLog.i(StringBuilderCache.release(sb2));
                                InterfaceC1848670y6A interfaceC1848670y6A = (InterfaceC1848670y6A) XBridgeKTXKt.createXModel(InterfaceC1848670y6A.class);
                                interfaceC1848670y6A.setUid(iMUser.getUid());
                                interfaceC1848670y6A.setSecUid(iMUser.getSecUid());
                                interfaceC1848670y6A.setName(iMUser.getNickname());
                                UrlModel avatarThumb = iMUser.getAvatarThumb();
                                if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null) {
                                    str = urlList.get(0);
                                } else {
                                    str = null;
                                }
                                interfaceC1848670y6A.setAvatarUrl(str);
                                arrayList.add(interfaceC1848670y6A);
                            }
                            interfaceC1848660y69.setContactList(arrayList);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                        completionBlock.onFailure(100, "不合法的scene", null);
                    }
                });
            }
        };
    }
}
