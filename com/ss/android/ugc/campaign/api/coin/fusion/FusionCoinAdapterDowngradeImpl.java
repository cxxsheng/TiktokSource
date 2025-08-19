package com.ss.android.ugc.campaign.api.coin.fusion;

import X.C1107600eot;
import X.C1107670ep0;
import X.C1108120epj;
import X.InterfaceC1107750ep8;
import android.content.Context;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FusionCoinAdapterDowngradeImpl implements IFusionCoinAdapter {
    public final C1108120epj eventHelper = new InterfaceC1107750ep8() { // from class: X.0epj
        @Override // X.InterfaceC1107750ep8
        public final void LIZ(String str) {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LIZLLL(String str) {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LJ() {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LJFF() {
        }

        @Override // X.InterfaceC1107750ep8
        public final void LJI() {
        }
    };

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void activePendant(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void closePendant() {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void dealCoinConf(C1107600eot c1107600eot, C1107670ep0 c1107670ep0) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void doOriginClick(Context context) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void doneTask(boolean z, Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public void jumpSchema(String schema, Context context) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public void notifyAvoidCountVideo(List<String> videoList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
    }

    public void notifyPageDate(List<String> pageList) {
        Intrinsics.checkNotNullParameter(pageList, "pageList");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void notifyPositionChange(float f, float f2) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void openSchemaDialog(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void reportOldPendantClickEvent(boolean z, Object obj) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void reportOldPendantShowEvent(boolean z, Object obj) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void reportSubPendantClickEvent(String str) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void reportSubPendantShowEvent(String str) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void requestPendantData(Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void setNotActivate(boolean z) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public void updatePendantData(Object obj, Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public InterfaceC1107750ep8 eventHelper() {
        return this.eventHelper;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public List<String> getAvoidCountVideoList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public List<String> getPageList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public Pair<Float, Float> getNowPositionXY() {
        Float fValueOf = Float.valueOf(0.0f);
        return new Pair<>(fValueOf, fValueOf);
    }
}
