package com.bytedance.android.xr.widget.dialog;

import X.AbstractC1814990xDq;
import X.C1273404rp;
import X.C1811430x86;
import X.C1814130xCS;
import X.C1814170xCW;
import X.C1814590xDC;
import X.C1817110xHG;
import X.C1822560xQ3;
import X.C1824700xTV;
import X.InterfaceC1814580xDB;
import X.InterfaceC1816770xGi;
import X.InterfaceC1818620xJh;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.dialog.XrParticipantListDialog;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrParticipantListDialog extends BottomSheetDialog {
    public static final C1814590xDC Companion = new Object() { // from class: X.0xDC
    };
    public GridLayoutManager mManagerLayout;
    public C1814170xCW mParticipantListAdapter;
    public AppCompatTextView mParticipantListCount;
    public RecyclerView mParticipantListRecyclerView;
    public View mRootView;
    public InterfaceC1816770xGi roomActionCallback;
    public final String roomId;
    public final XrRoomInfo roomInfoOpt;

    public final C1814170xCW getMParticipantListAdapter() {
        return this.mParticipantListAdapter;
    }

    public final InterfaceC1816770xGi getRoomActionCallback() {
        return this.roomActionCallback;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final XrRoomInfo getRoomInfoOpt() {
        return this.roomInfoOpt;
    }

    private final int getItemDecoration() {
        return (ScreenUtils.getScreenWidth(getContext()) - (C1814130xCS.LIZ(72).intValue() * 4)) / 5;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.roomId);
        InterfaceC1816770xGi interfaceC1816770xGi = this.roomActionCallback;
        if (interfaceC1816770xGi != null && xrRoomInfoLIZJ != null) {
            xrRoomInfoLIZJ.LJJJJIZL(interfaceC1816770xGi);
        }
    }

    private final int getDialogHeight() {
        if (PadCustomViewServiceImpl.LIZIZ().LJI()) {
            return (Math.min(UIUtils.getScreenHeight(getContext()), UIUtils.getScreenWidth(getContext())) * 3) / 4;
        }
        return (UIUtils.getScreenHeight(getContext()) * 3) / 4;
    }

    private final void initParticipantsView() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrParticipantListDialog", "initParticipantsView", null, 4);
        this.mParticipantListRecyclerView = (RecyclerView) findViewById(R.id._5d__res_0x7f0acba5);
        this.mManagerLayout.setRecycleChildrenOnDetach(true);
        RecyclerView recyclerView = this.mParticipantListRecyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        RecyclerView recyclerView2 = this.mParticipantListRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setItemViewCacheSize(4);
        }
        RecyclerView recyclerView3 = this.mParticipantListRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(this.mManagerLayout);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1814170xCW c1814170xCW = new C1814170xCW(context, getItemDecoration(), new ALambdaS867S0100000_36(this, 225));
        this.mParticipantListAdapter = c1814170xCW;
        RecyclerView recyclerView4 = this.mParticipantListRecyclerView;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(c1814170xCW);
        }
        fetchParticipantListData();
    }

    private final void fetchParticipantListData() {
        AbstractC1814990xDq abstractC1814990xDq;
        String roomId;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        final XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.roomId);
        if (xrRoomInfoLIZJ != null && (abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ) != null && abstractC1814990xDq.LJIIIIZZ()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchParticipantListData roomId = ");
            ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
            if (serverRoom != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            sb.append(roomId);
            C1822560xQ3.LIZLLL(xrRtcLogger, "XrParticipantListDialog", StringBuilderCache.release(sb), null, 4);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<ServerRoomParticipant> listLJIILL = xrRoomInfoLIZJ.LJIILL();
            if (listLJIILL != null) {
                for (ServerRoomParticipant serverRoomParticipant : listLJIILL) {
                    C1824700xTV c1824700xTV = XrUserManager.LIZ.get(Long.valueOf(serverRoomParticipant.getUserImUid()));
                    if (c1824700xTV == null) {
                        arrayList2.add(serverRoomParticipant);
                        c1824700xTV = new C1824700xTV(String.valueOf(serverRoomParticipant.getUserImUid()), serverRoomParticipant.getUserSecUid(), null, null, null, 0, 0, 0, null, false, false, false);
                    }
                    arrayList.add(c1824700xTV);
                }
            }
            C1814170xCW c1814170xCW = this.mParticipantListAdapter;
            if (c1814170xCW != null) {
                synchronized (c1814170xCW) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("refreshParticipantList participantList = ");
                    sb2.append(arrayList.size());
                    C1822560xQ3.LIZLLL(xrRtcLogger2, "XrParticipantListAdapter", StringBuilderCache.release(sb2), null, 4);
                    CopyOnWriteArrayList<C1811430x86> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    copyOnWriteArrayList.add(new C1811430x86(2, null));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        copyOnWriteArrayList.add(new C1811430x86(1, (C1824700xTV) it.next()));
                    }
                    c1814170xCW.c = copyOnWriteArrayList;
                    c1814170xCW.notifyDataSetChanged();
                }
            }
            AppCompatTextView appCompatTextView = this.mParticipantListCount;
            if (appCompatTextView != null) {
                String string = getContext().getString(R.string.__res_0x7f11b9f7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                appCompatTextView.setText(str);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1814580xDB interfaceC1814580xDB = (InterfaceC1814580xDB) it2.next();
                XrUserManager.LJI(interfaceC1814580xDB.getUserImUid(), interfaceC1814580xDB.getUserSecUid(), new InterfaceC1818620xJh() { // from class: X.0x85
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str2) {
                    }

                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        String strLJI;
                        Intrinsics.checkNotNullParameter(user, "user");
                        C1814170xCW mParticipantListAdapter = this.LIZ.getMParticipantListAdapter();
                        if (mParticipantListAdapter != null) {
                            synchronized (mParticipantListAdapter) {
                                XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("refreshParticipantList updateParticipant = [");
                                sb3.append(user.LIZJ());
                                sb3.append(": ");
                                sb3.append(user.LJI());
                                sb3.append(']');
                                C1822560xQ3.LIZLLL(xrRtcLogger3, "XrParticipantListAdapter", StringBuilderCache.release(sb3), null, 4);
                                CopyOnWriteArrayList<C1811430x86> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                                Iterator<C1811430x86> it3 = mParticipantListAdapter.c.iterator();
                                while (it3.hasNext()) {
                                    C1811430x86 next = it3.next();
                                    C1824700xTV c1824700xTV2 = next.LIZIZ;
                                    if (c1824700xTV2 != null) {
                                        strLJI = c1824700xTV2.LJI();
                                    } else {
                                        strLJI = null;
                                    }
                                    if (Intrinsics.areEqual(strLJI, user.LJI())) {
                                        copyOnWriteArrayList2.add(new C1811430x86(1, user));
                                    } else {
                                        copyOnWriteArrayList2.add(next);
                                    }
                                }
                                mParticipantListAdapter.c = copyOnWriteArrayList2;
                            }
                        }
                    }
                });
            }
            if (this.roomActionCallback == null) {
                this.roomActionCallback = new InterfaceC1816770xGi() { // from class: X.0x89
                    @Override // X.InterfaceC1816770xGi
                    public final void LJI(boolean z) {
                    }

                    @Override // X.InterfaceC1816770xGi
                    public final void LJII(long j, String str2, boolean z) {
                    }

                    @Override // X.InterfaceC1816770xGi
                    public final void LJIIIZ(BizInfo bizInfo) {
                    }

                    @Override // X.InterfaceC1816770xGi
                    public final void LIZJ(String str2, long j, CameraState status) {
                        Intrinsics.checkNotNullParameter(status, "status");
                    }

                    @Override // X.InterfaceC1816770xGi
                    public final void LIZLLL(String str2, long j, RecordState status) {
                        Intrinsics.checkNotNullParameter(status, "status");
                    }

                    @Override // X.InterfaceC1816770xGi
                    public final void LJIILJJIL(String str2, UpdateAction updateAction, long j, int i, Integer num) {
                        C1814170xCW mParticipantListAdapter;
                        String strLJI;
                        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                        int i2 = C1812710xAA.LIZ[updateAction.ordinal()];
                        String userSecUid = null;
                        if (i2 != 1) {
                            if (i2 == 2 && (mParticipantListAdapter = this.getMParticipantListAdapter()) != null) {
                                synchronized (mParticipantListAdapter) {
                                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("removeParticipant imUid: ");
                                    sb3.append(j);
                                    C1822560xQ3.LIZLLL(xrRtcLogger3, "XrParticipantListAdapter", StringBuilderCache.release(sb3), null, 4);
                                    Iterator<C1811430x86> it3 = mParticipantListAdapter.c.iterator();
                                    C1811430x86 c1811430x86 = null;
                                    while (it3.hasNext()) {
                                        C1811430x86 next = it3.next();
                                        C1824700xTV c1824700xTV2 = next.LIZIZ;
                                        if (c1824700xTV2 != null) {
                                            strLJI = c1824700xTV2.LJI();
                                        } else {
                                            strLJI = null;
                                        }
                                        if (Intrinsics.areEqual(strLJI, String.valueOf(j))) {
                                            c1811430x86 = next;
                                        }
                                    }
                                    mParticipantListAdapter.c.remove(c1811430x86);
                                    mParticipantListAdapter.notifyDataSetChanged();
                                }
                                return;
                            }
                            return;
                        }
                        ServerRoomParticipant serverRoomParticipantLJI = xrRoomInfoLIZJ.LJI(Long.valueOf(j));
                        if (serverRoomParticipantLJI != null) {
                            userSecUid = serverRoomParticipantLJI.getUserSecUid();
                        }
                        final XrParticipantListDialog xrParticipantListDialog = this;
                        XrUserManager.LJI(j, userSecUid, new InterfaceC1818620xJh() { // from class: X.0x84
                            @Override // X.InterfaceC1818620xJh
                            public final void onFail(String str3) {
                            }

                            @Override // X.InterfaceC1818620xJh
                            public final void LIZ(C1824700xTV user) {
                                String strLJI2;
                                Intrinsics.checkNotNullParameter(user, "user");
                                C1814170xCW mParticipantListAdapter2 = xrParticipantListDialog.getMParticipantListAdapter();
                                if (mParticipantListAdapter2 != null) {
                                    synchronized (mParticipantListAdapter2) {
                                        XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("addParticipant imUid: ");
                                        sb4.append(user.LJI());
                                        C1822560xQ3.LIZLLL(xrRtcLogger4, "XrParticipantListAdapter", StringBuilderCache.release(sb4), null, 4);
                                        CopyOnWriteArrayList<C1811430x86> copyOnWriteArrayList2 = mParticipantListAdapter2.c;
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator<C1811430x86> it4 = copyOnWriteArrayList2.iterator();
                                        while (it4.hasNext()) {
                                            C1811430x86 next2 = it4.next();
                                            C1824700xTV c1824700xTV3 = next2.LIZIZ;
                                            if (c1824700xTV3 != null) {
                                                strLJI2 = c1824700xTV3.LJI();
                                            } else {
                                                strLJI2 = null;
                                            }
                                            if (Intrinsics.areEqual(strLJI2, user.LJI())) {
                                                arrayList3.add(next2);
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            mParticipantListAdapter2.c.add(new C1811430x86(1, user));
                                        }
                                        mParticipantListAdapter2.notifyDataSetChanged();
                                    }
                                }
                            }
                        });
                    }
                };
            }
            InterfaceC1816770xGi interfaceC1816770xGi = this.roomActionCallback;
            if (interfaceC1816770xGi != null) {
                xrRoomInfoLIZJ.LJJIZ(interfaceC1816770xGi);
            }
        }
    }

    public final void setMParticipantListAdapter(C1814170xCW c1814170xCW) {
        this.mParticipantListAdapter = c1814170xCW;
    }

    public final void setRoomActionCallback(InterfaceC1816770xGi interfaceC1816770xGi) {
        this.roomActionCallback = interfaceC1816770xGi;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4560);
        View viewFindViewById = findViewById(R.id.root);
        this.mRootView = viewFindViewById;
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = getDialogHeight();
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id._5d9_res_0x7f0acba3);
        this.mParticipantListCount = appCompatTextView;
        if (appCompatTextView != null) {
            int itemDecoration = getItemDecoration() + C1814130xCS.LIZ(4).intValue();
            ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.leftMargin = itemDecoration;
            marginLayoutParams.setMarginStart(itemDecoration);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, layoutParams2);
        }
        View view = this.mRootView;
        if (view != null) {
            C1273404rp.LIZ(this, view);
        }
        View view2 = this.mRootView;
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0xDD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    int measuredHeight;
                    View view3 = this.a.mRootView;
                    if (view3 != null) {
                        parent = view3.getParent();
                    } else {
                        parent = null;
                    }
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
                    if (bottomSheetBehaviorFrom != null) {
                        View view4 = this.a.mRootView;
                        if (view4 != null) {
                            measuredHeight = view4.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        bottomSheetBehaviorFrom.setPeekHeight(measuredHeight);
                    }
                }
            });
        }
        initParticipantsView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrParticipantListDialog(Context context, String str, XrRoomInfo xrRoomInfo) {
        super(context, R.style.__res_0x7f120cfc);
        Intrinsics.checkNotNullParameter(context, "context");
        this.roomId = str;
        this.roomInfoOpt = xrRoomInfo;
        this.mManagerLayout = new WrapGridLayoutManager(context, 4, 0);
    }
}
