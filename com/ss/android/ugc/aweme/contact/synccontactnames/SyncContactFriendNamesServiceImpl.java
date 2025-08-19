package com.ss.android.ugc.aweme.contact.synccontactnames;

import X.C116B;
import X.C192214101p;
import X.C1D5L;
import X.InterfaceC1149710fuo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesModel;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesShowBeat;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesCellAdapter;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SyncContactFriendNamesServiceImpl implements InterfaceC1149710fuo {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final Function1<Triple<String, String, String>, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public C192214101p LJ;
    public boolean LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC1149710fuo
    public final SyncContactFriendNamesCellAdapter LJ() {
        return (SyncContactFriendNamesCellAdapter) this.LJII.getValue();
    }

    @Override // X.InterfaceC1149710fuo
    public final Observable<?> LIZ() {
        SyncContactFriendNamesModel syncContactFriendNamesModel = (SyncContactFriendNamesModel) this.LJIIIZ.getValue();
        if (syncContactFriendNamesModel != null) {
            return syncContactFriendNamesModel.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1149710fuo
    public final void LIZLLL() {
        SyncContactFriendNamesCellAdapter syncContactFriendNamesCellAdapter = (SyncContactFriendNamesCellAdapter) this.LJII.getValue();
        if (syncContactFriendNamesCellAdapter != null) {
            syncContactFriendNamesCellAdapter.LLLLIL(null);
        }
        Function0<Unit> function0 = this.LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
        ALog.i("sync_contact_names", "hide cell");
    }

    @Override // X.InterfaceC1149710fuo
    public final void LJFF() {
        MutableLiveData<List<UserLiteStruct>> mutableLiveData;
        List<UserLiteStruct> value;
        if (this.LJ != null && (mutableLiveData = ((C116B) this.LJIIIIZZ.getValue()).LIZIZ) != null && (value = mutableLiveData.getValue()) != null && !value.isEmpty()) {
            LJI();
        } else {
            ALog.i("sync_contact_names", "not show dialog: cell empty");
        }
    }

    public final void LJI() {
        MutableLiveData<List<UserLiteStruct>> mutableLiveData;
        FragmentManager childFragmentManager = this.LIZ.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        SyncContactFriendNamesDialogFragment syncContactFriendNamesDialogFragment = new SyncContactFriendNamesDialogFragment();
        syncContactFriendNamesDialogFragment.setModel((SyncContactFriendNamesModel) this.LJIIIZ.getValue());
        C116B c116b = (C116B) this.LJIIIIZZ.getValue();
        if (c116b != null) {
            mutableLiveData = c116b.LIZIZ;
        } else {
            mutableLiveData = null;
        }
        syncContactFriendNamesDialogFragment.setUserListLiveData(mutableLiveData);
        syncContactFriendNamesDialogFragment.setRemoveExcludeUserIds(new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.contact.synccontactnames.SyncContactFriendNamesServiceImpl$showDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
                List<? extends String> uids = list;
                Intrinsics.checkNotNullParameter(uids, "uids");
                C116B c116b2 = (C116B) this.this$0.LJIIIIZZ.getValue();
                if (c116b2 != null) {
                    Iterator<Map.Entry<UserLiteStruct, Boolean>> it = c116b2.LIZJ.entrySet().iterator();
                    while (it.hasNext()) {
                        if (!CollectionsKt___CollectionsKt.contains(uids, it.next().getKey().getUid())) {
                            it.remove();
                        }
                    }
                    c116b2.LIZIZ();
                }
                return Unit.INSTANCE;
            }
        });
        syncContactFriendNamesDialogFragment.setDismissCell(new ALambdaS869S0100000_38(this, 166));
        syncContactFriendNamesDialogFragment.setEnterFrom(this.LIZIZ);
        syncContactFriendNamesDialogFragment.show(childFragmentManager, "sync_contact_friend_names_dialog");
    }

    @Override // X.InterfaceC1149710fuo
    public final void LIZIZ() {
        MutableLiveData<List<UserLiteStruct>> mutableLiveData;
        String str;
        String str2;
        if (!this.LJFF) {
            ALog.i("sync_contact_names", "not show cell: disable");
            return;
        }
        if (this.LJI) {
            ALog.i("sync_contact_names", "not show cell: hide forever");
            return;
        }
        C116B c116b = (C116B) this.LJIIIIZZ.getValue();
        String str3 = null;
        if (c116b != null && (mutableLiveData = c116b.LIZIZ) != null) {
            List<UserLiteStruct> value = mutableLiveData.getValue();
            boolean z = false;
            if (value != null && !value.isEmpty()) {
                SyncContactFriendNamesCellAdapter syncContactFriendNamesCellAdapter = (SyncContactFriendNamesCellAdapter) this.LJII.getValue();
                if (syncContactFriendNamesCellAdapter != null) {
                    syncContactFriendNamesCellAdapter.LLLLIL(this.LJ);
                }
                Function1<Triple<String, String, String>, Unit> function1 = this.LIZJ;
                if (function1 != null) {
                    C192214101p c192214101p = this.LJ;
                    if (c192214101p != null) {
                        str = c192214101p.LIZ;
                        str2 = c192214101p.LIZIZ;
                        str3 = c192214101p.LIZJ;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    function1.invoke(new Triple<>(str, str2, str3));
                    SyncContactFriendNamesShowBeat.LJ.getClass();
                    ((C1D5L) SyncContactFriendNamesShowBeat.LJI.getValue()).trigger();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show cell: ");
                if (this.LJ != null) {
                    z = true;
                }
                sb.append(z);
                ALog.i("sync_contact_names", StringBuilderCache.release(sb));
                return;
            }
        }
        ALog.i("sync_contact_names", "not show cell: list empty");
    }

    @Override // X.InterfaceC1149710fuo
    public final void LIZJ(boolean z) {
        this.LJFF = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SyncContactFriendNamesServiceImpl(Fragment fragment, String enterFrom, Function1<? super Triple<String, String, String>, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = fragment;
        this.LIZIZ = enterFrom;
        this.LIZJ = function1;
        this.LIZLLL = function0;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 163));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 164));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 165));
    }
}
