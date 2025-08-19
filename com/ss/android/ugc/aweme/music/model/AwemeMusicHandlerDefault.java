package com.ss.android.ugc.aweme.music.model;

import X.C0JY2;
import X.InterfaceC1344570kz6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AwemeMusicHandlerDefault implements IAwemeMusicHandler {
    @Override // com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler
    public final InterfaceC1344570kz6 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new InterfaceC1344570kz6() { // from class: com.ss.android.ugc.aweme.music.model.AwemeMusicHandlerDefault$getMusicAdapterDelegate$1
            @Override // X.InterfaceC1344570kz6
            public final void LIZ(FrameLayout frameLayout) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LIZJ(C0JY2 c0jy2) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LIZLLL(RecyclerView.ViewHolder viewHolder, int i, Object obj, boolean z, ItemMobParam itemMobParam) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LJ(boolean z) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LJFF(RecyclerView.ViewHolder viewHolder) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void LJIIIZ(boolean z, String str, String str2, FrameLayout frameLayout, Fragment fragment2) {
            }

            @Override // X.InterfaceC1344570kz6
            public final void onPause() {
            }

            @Override // X.InterfaceC1344570kz6
            public final void onResume() {
            }

            @Override // X.InterfaceC1344570kz6
            public final RecyclerView.ViewHolder LJII(ViewGroup viewGroup, int i, RecyclerView recyclerView, RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
                Context context;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                } else {
                    context = null;
                }
                final View view = new View(context);
                return new RecyclerView.ViewHolder(view) { // from class: com.ss.android.ugc.aweme.music.model.AwemeMusicHandlerDefault$getMusicAdapterDelegate$1$createViewHolder$1
                };
            }
        };
    }
}
