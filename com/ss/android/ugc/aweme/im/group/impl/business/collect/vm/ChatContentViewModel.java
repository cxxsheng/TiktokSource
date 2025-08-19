package com.ss.android.ugc.aweme.im.group.impl.business.collect.vm;

import X.AbstractC1730540v1d;
import X.C1732450v4i;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C529980Kjh;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatContentViewModel extends BaseMediaViewModel {
    public static final /* synthetic */ int A = 0;
    public Message o;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10606t;
    public boolean u;
    public boolean x;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(370));
    public int p = 21;
    public final List<Message> q = new ArrayList();
    public final Map<String, Aweme> r = new LinkedHashMap();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 793));
    public boolean v = true;
    public boolean w = true;
    public String y = "";
    public String z = "";

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AbstractC1730540v1d el1() {
        return (AbstractC1730540v1d) this.s.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        el1().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void init() {
        super.init();
        this.d.postValue("refresh");
        if (this.o != null && el1().LIZIZ().isEmpty()) {
            el1().LIZ(this);
            List<Message> listLIZIZ = el1().LIZIZ();
            Message message = this.o;
            Intrinsics.checkNotNull(message);
            listLIZIZ.add(message);
            if (this.o != null) {
                this.x = true;
                ImTask.callInBackground("firstLoadMessage", new ACallableS421S0100000_34(this, 38)).continueWith(new AContinuationS679S0100000_34(this, 22));
                return;
            }
            return;
        }
        this.d.postValue("first_load");
    }

    public final String dl1(long j) {
        if (j > 9) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        if (list != null) {
            for (Object obj : list) {
                int iIndexOf = this.c.indexOf(obj);
                if (iIndexOf >= 0 && iIndexOf < this.c.size()) {
                    this.c.set(iIndexOf, obj);
                }
            }
        }
    }

    public final void fl1(List<Message> list, boolean z) {
        String str;
        ((ArrayList) this.q).clear();
        if (this.o != null && this.c.isEmpty() && this.x) {
            int[] iArr = this.i;
            Message message = this.o;
            Intrinsics.checkNotNull(message);
            if (ArraysKt___ArraysKt.contains(iArr, message.getMsgType())) {
                List<Message> list2 = this.q;
                Message message2 = this.o;
                Intrinsics.checkNotNull(message2);
                ((ArrayList) list2).add(message2);
            }
        }
        ((ArrayList) this.q).addAll(list);
        boolean zIsEmpty = this.c.isEmpty();
        this.c.addAll(0, CollectionsKt___CollectionsKt.reversed(this.q));
        if (z) {
            MutableLiveData<String> mutableLiveData = this.d;
            if (zIsEmpty) {
                str = "first_load";
            } else {
                str = "load_older";
            }
            mutableLiveData.postValue(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        Integer numValueOf;
        int size;
        boolean z2;
        String str;
        C529980Kjh.LJII(this, list, z);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadNewer ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" success: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.u = false;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size < this.p) {
            this.w = false;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        ((ArrayList) this.q).clear();
        ((ArrayList) this.q).addAll(list);
        if (!this.x && !this.c.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c.addAll(this.q);
        MutableLiveData<String> mutableLiveData = this.d;
        if (z2) {
            str = "first_load";
        } else {
            str = "load_newer";
        }
        mutableLiveData.postValue(str);
        this.x = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        Integer numValueOf;
        int size;
        C529980Kjh.LJIIIZ(this, list, z);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadOlder ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" success: ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.f10606t = false;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size < this.p) {
            this.v = false;
        }
        if (this.x) {
            if (list == null) {
                list = new ArrayList<>();
            }
            fl1(list, false);
            el1().LIZLLL(this.p);
            this.u = true;
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        fl1(list, true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel
    public final void al1(View view, Message msg, Bundle bundle) throws NumberFormatException {
        int imageIndex;
        String itemId;
        String queryParameter;
        Bundle bundle2 = bundle;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Context context = this.b;
        if (context == null) {
            return;
        }
        if (C1754270vdu.LIZIZ().LJJJJI(msg)) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(msg.getIndex());
            String strRelease = StringBuilderCache.release(sb);
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(msg, true);
            if (baseContentLJLIL instanceof SharePhotosContent) {
                SharePhotosContent sharePhotosContent = (SharePhotosContent) baseContentLJLIL;
                imageIndex = sharePhotosContent.getImageIndex();
                itemId = sharePhotosContent.getItemId();
                if (itemId != null) {
                    strRelease = itemId;
                }
            } else {
                if (baseContentLJLIL instanceof ImBulletViewContent) {
                    ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContentLJLIL;
                    String schema = imBulletViewContent.getSchema();
                    itemId = imBulletViewContent.getItemId();
                    if (itemId == null) {
                        itemId = strRelease;
                    }
                    try {
                        Uri uri = Uri.parse(schema);
                        if (uri != null && (queryParameter = uri.getQueryParameter("photos_position")) != null) {
                            imageIndex = Integer.parseInt(queryParameter);
                            strRelease = itemId;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.col.vm.ChatContentViewModel", "gotdetfe", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("goToDetailFeed schema pase error ");
                        sb2.append(schema);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                    }
                    strRelease = itemId;
                }
                imageIndex = 0;
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getSearch().LIZJ();
            bundle2.putInt("photos_position", imageIndex);
            platformAbility.getSearch().LJFF();
            bundle2.putInt("images_jump", 1);
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            SessionInfo sessionInfoZk1 = Zk1(msg, context);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(msg);
            C1732450v4i c1732450v4i = new C1732450v4i();
            int[] iArr = this.i;
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i != 150) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            c1732450v4i.LIZ = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            iChatRoomServiceLIZIZ.LJJJJJL(view, msg, strRelease, true, null, sessionInfoZk1, listListOf, bundle2, false, c1732450v4i);
            return;
        }
        C1745020vOz.LJII(context, R.string.__res_0x7f114275, 0, 12);
    }
}
