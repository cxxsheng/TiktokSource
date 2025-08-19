package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public SearchDelegate() {
        this(ILASDKDouyinJNI.new_SearchDelegate(), true);
        ILASDKDouyinJNI.SearchDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.SearchDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.SearchDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchDelegate searchDelegate) {
        if (searchDelegate == null) {
            return 0L;
        }
        return searchDelegate.swigCPtr;
    }

    public void SearchCallback(SearchResultEx searchResultEx) {
        if (getClass() == SearchDelegate.class) {
            ILASDKDouyinJNI.SearchDelegate_SearchCallback(this.swigCPtr, this, SearchResultEx.getCPtr(searchResultEx), searchResultEx);
        } else {
            ILASDKDouyinJNI.SearchDelegate_SearchCallbackSwigExplicitSearchDelegate(this.swigCPtr, this, SearchResultEx.getCPtr(searchResultEx), searchResultEx);
        }
    }

    public SearchDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
