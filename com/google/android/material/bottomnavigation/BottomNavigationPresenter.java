package com.google.android.material.bottomnavigation;

import X.C1CJC;
import X.C1CJG;
import X.C1CJJ;
import X.C1CJK;
import X.C1CJL;
import X.C1CJN;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* loaded from: classes43.dex */
public class BottomNavigationPresenter implements C1CJN {
    public int id;
    public C1CJJ menu;
    public BottomNavigationMenuView menuView;
    public boolean updateSuspended;

    @Override // X.C1CJN
    public boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public boolean flagActionItems() {
        return false;
    }

    @Override // X.C1CJN
    public void onCloseMenu(C1CJJ c1cjj, boolean z) {
    }

    @Override // X.C1CJN
    public boolean onSubMenuSelected(C1CJL c1cjl) {
        return false;
    }

    @Override // X.C1CJN
    public void setCallback(C1CJG c1cjg) {
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.bottomnavigation.BottomNavigationPresenter.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };
        public int selectedItemId;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.selectedItemId = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.selectedItemId);
        }
    }

    @Override // X.C1CJN
    public int getId() {
        return this.id;
    }

    @Override // X.C1CJN
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.selectedItemId = this.menuView.getSelectedItemId();
        return savedState;
    }

    public C1CJC getMenuView(ViewGroup viewGroup) {
        return this.menuView;
    }

    public void setBottomNavigationMenuView(BottomNavigationMenuView bottomNavigationMenuView) {
        this.menuView = bottomNavigationMenuView;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setUpdateSuspended(boolean z) {
        this.updateSuspended = z;
    }

    @Override // X.C1CJN
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.menuView.tryRestoreSelectedItemId(((SavedState) parcelable).selectedItemId);
        }
    }

    @Override // X.C1CJN
    public void updateMenuView(boolean z) {
        if (this.updateSuspended) {
            return;
        }
        if (z) {
            this.menuView.buildMenuView();
        } else {
            this.menuView.updateMenuView();
        }
    }

    @Override // X.C1CJN
    public void initForMenu(Context context, C1CJJ c1cjj) {
        this.menu = c1cjj;
        this.menuView.initialize(c1cjj);
    }
}
